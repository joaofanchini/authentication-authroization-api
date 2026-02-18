package br.com.study.authenticationauthorization.app.usecase.searchCourse;

import br.com.study.authenticationauthorization.app.model.course.CourseOutputModel;
import br.com.study.authenticationauthorization.app.port.out.AccessPolicy;
import br.com.study.authenticationauthorization.app.port.out.CourseRepository;
import br.com.study.authenticationauthorization.domain.service.CourseCalculateService;

public class SearchCourseInteractor implements br.com.study.authenticationauthorization.app.port.in.SearchCourseUseCase {

    private final CourseRepository courseRepository;
    private final CourseCalculateService courseCalculateService;
    private final AccessPolicy accessPolicy;

    public SearchCourseInteractor(CourseRepository courseRepository,
                                  CourseCalculateService courseCalculateService,
                                  AccessPolicy accessPolicy) {
        this.courseRepository = courseRepository;
        this.courseCalculateService = courseCalculateService;
        this.accessPolicy = accessPolicy;
    }

    @Override
    public Iterable<CourseOutputModel> findAll() {
        return courseRepository.findAll().stream()
                .map(course -> {
                    var model = new CourseOutputModel(course.getId(), course.getName());
                    if (accessPolicy.canSeeCoursesValue()) {
                        model.setValue(courseCalculateService.calculateCourse(course));
                    }
                    return model;
                })
                .toList();

    }
}
