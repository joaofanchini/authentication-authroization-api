package br.com.study.authenticationauthorization.app.port.in;

import br.com.study.authenticationauthorization.app.model.course.CourseOutputModel;
import br.com.study.authenticationauthorization.app.usecase.createCourse.model.CreateCourseCommandModel;

public interface CreateCourseUseCase {
    CourseOutputModel execute(CreateCourseCommandModel command);
}
