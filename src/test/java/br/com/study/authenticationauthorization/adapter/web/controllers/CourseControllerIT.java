package br.com.study.authenticationauthorization.adapter.web.controllers;

import br.com.study.authenticationauthorization.adapter.web.model.request.CourseRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
class CourseControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Deve listar cursos para usuário com role USER sem campo value")
    @WithMockUser(username = "andre", authorities = {"USER"})
    void shouldListCoursesForUser() throws Exception {
        mockMvc.perform(get("/course"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].name", is("CURSO 1")))
                .andExpect(jsonPath("$[0].value").doesNotExist());
    }

    @Test
    @DisplayName("Deve listar cursos para usuário com role ADMIN com campo value")
    @WithMockUser(username = "joao", authorities = {"ADMIN"})
    void shouldListCoursesForAdmin() throws Exception {
        mockMvc.perform(get("/course"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].name", is("CURSO 1")))
                .andExpect(jsonPath("$[0].value", notNullValue()));
    }

    @Test
    @DisplayName("Deve criar curso com sucesso para usuário ADMIN e converter nome para MAIÚSCULO")
    @WithMockUser(username = "joao", authorities = {"ADMIN"})
    void shouldCreateCourseForAdmin() throws Exception {
        CourseRequest request = new CourseRequest();
        request.setId("2");
        request.setName("Novo Curso");

        mockMvc.perform(post("/course")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is("2")))
                .andExpect(jsonPath("$.name", is("NOVO CURSO")));

        // Verifica se o curso foi adicionado
        mockMvc.perform(get("/course"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    @DisplayName("Deve retornar 403 ao tentar criar curso com usuário USER")
    @WithMockUser(username = "andre", authorities = {"USER"})
    void shouldReturnForbiddenWhenUserTriesToCreateCourse() throws Exception {
        CourseRequest request = new CourseRequest();
        request.setId("3");
        request.setName("Curso Proibido");

        mockMvc.perform(post("/course")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.statusCode", is(403)))
                .andExpect(jsonPath("$.message", is("You don't have access to this resource")));
    }

    @Test
    @DisplayName("Deve retornar 401 ao acessar sem autenticação")
    void shouldReturnUnauthorizedWhenNotAuthenticated() throws Exception {
        mockMvc.perform(get("/course"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.statusCode", is(401)))
                .andExpect(jsonPath("$.message", is("Invalid username and password")));
    }
}
