package br.com.study.authenticationauthorization.app.usecase.createCourse;

import br.com.study.authenticationauthorization.app.model.course.CourseOutputModel;
import br.com.study.authenticationauthorization.app.port.out.CourseRepository;
import br.com.study.authenticationauthorization.app.usecase.createCourse.model.CreateCourseCommandModel;
import br.com.study.authenticationauthorization.domain.exception.DuplicateCourseNameException;
import br.com.study.authenticationauthorization.domain.model.Course;

public class CreateCourseInteractor implements br.com.study.authenticationauthorization.app.port.in.CreateCourseUseCase {

    private final CourseRepository courseRepository;

    public CreateCourseInteractor(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public CourseOutputModel execute(CreateCourseCommandModel command) {
        if (courseRepository.existsByName(command.getName())) {
            throw new DuplicateCourseNameException(command.getName());
        }
        Course courseSaved = courseRepository.save(new Course(command.getId(), command.getName()));
        return new CourseOutputModel(courseSaved.getId(), courseSaved.getName());
    }
}
