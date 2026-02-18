package br.com.study.authenticationauthorization.config.security;

import br.com.study.authenticationauthorization.app.security.Role;
import br.com.study.authenticationauthorization.adapter.web.model.response.ApiResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.Nonnull;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;

import java.io.IOException;
import java.util.List;

@EnableWebSecurity
@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        return new InMemoryUserDetailsManager(
                List.of(
                        new User("andre", passwordEncoder.encode("123"), List.of(new SimpleGrantedAuthority(Role.USER.name()))),
                        new User("joao", passwordEncoder.encode("123"), List.of(new SimpleGrantedAuthority(Role.ADMIN.name())))
                )
        );
    }

    @Bean
    public SecurityFilterChain customFilterChain(HttpSecurity http, UserDetailsService userDetailsService) throws Exception {
        return http.httpBasic(custom -> custom.authenticationEntryPoint(new CustomAuthenticationEntryPoint()))
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(custom -> custom.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> {
                    auth.requestMatchers(HttpMethod.GET, "/course").hasAnyAuthority(Role.ADMIN.name(), Role.USER.name());
                    auth.requestMatchers(HttpMethod.POST, "/course").hasAuthority(Role.ADMIN.name());
                    auth.anyRequest().authenticated();
                })
                .userDetailsService(userDetailsService)
                .exceptionHandling(handler -> handler
                        .accessDeniedHandler(new CustomDefinedHandler())
                )
                .build();
    }

    public static class CustomDefinedHandler implements AccessDeniedHandler {

        private final ApiResponse apiResponse = new ApiResponse(403, "You don't have access to this resource");

        @Override
        public void handle(@Nonnull HttpServletRequest request,
                           HttpServletResponse response,
                           @Nonnull AccessDeniedException accessDeniedException) throws IOException {
            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
            response.setStatus(apiResponse.getStatusCode());
            new ObjectMapper().writeValue(response.getOutputStream(), apiResponse);
        }
    }

    public static class CustomAuthenticationEntryPoint implements AuthenticationEntryPoint {

        private final ApiResponse apiResponse = new ApiResponse(401, "Invalid username and password");

        @Override
        public void commence(@Nonnull HttpServletRequest request,
                             HttpServletResponse response,
                             @Nonnull AuthenticationException authException) throws IOException {
            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
            response.setStatus(apiResponse.getStatusCode());
            new ObjectMapper().writeValue(response.getOutputStream(), apiResponse);
        }
    }

}
