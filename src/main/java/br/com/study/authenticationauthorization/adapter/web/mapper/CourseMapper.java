package br.com.study.authenticationauthorization.adapter.web.mapper;

import br.com.study.authenticationauthorization.app.model.course.CourseOutputModel;
import br.com.study.authenticationauthorization.app.usecase.createCourse.model.CreateCourseCommandModel;
import br.com.study.authenticationauthorization.adapter.web.model.request.CourseRequest;
import br.com.study.authenticationauthorization.adapter.web.model.response.CourseResponse;
import org.springframework.stereotype.Component;

@Component
public class CourseMapper {
    public CreateCourseCommandModel toDomain(CourseRequest request) {
        return new CreateCourseCommandModel(request.getId(), request.getName());
    }

    public CourseResponse toResponse(CourseOutputModel course) {
        return new CourseResponse(course.getId(), course.getName(), course.getValue());
    }
}
