package br.com.study.authenticationauthorization.app.port.in;

import br.com.study.authenticationauthorization.app.model.course.CourseOutputModel;

public interface SearchCourseUseCase {
    Iterable<CourseOutputModel> findAll();
}
