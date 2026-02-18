package br.com.study.authenticationauthorization.adapter.web.controllers;

import br.com.study.authenticationauthorization.app.port.in.CreateCourseUseCase;
import br.com.study.authenticationauthorization.app.port.in.SearchCourseUseCase;
import br.com.study.authenticationauthorization.adapter.web.mapper.CourseMapper;
import br.com.study.authenticationauthorization.adapter.web.model.request.CourseRequest;
import br.com.study.authenticationauthorization.adapter.web.model.response.CourseResponse;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.stream.StreamSupport;

@RestController
public class CourseController {

    private final SearchCourseUseCase searchCourseUseCase;
    private final CreateCourseUseCase createCourseUseCase;
    private final CourseMapper mapper;

    public CourseController(SearchCourseUseCase searchCourseUseCase,
                            CreateCourseUseCase createCourseUseCase,
                            CourseMapper mapper) {
        this.searchCourseUseCase = searchCourseUseCase;
        this.createCourseUseCase = createCourseUseCase;
        this.mapper = mapper;
    }

    @GetMapping("/course")
    public Iterable<CourseResponse> findAll(@AuthenticationPrincipal UserDetails user) {
        return StreamSupport.stream(searchCourseUseCase.findAll().spliterator(), false)
                .map(mapper::toResponse)
                .toList();
    }

    @PostMapping("/course")
    public CourseResponse create(@RequestBody CourseRequest request) {
        var command = mapper.toDomain(request);
        var newCourse = createCourseUseCase.execute(command);
        return mapper.toResponse(newCourse);
    }

}
