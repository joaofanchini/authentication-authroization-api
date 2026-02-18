package br.com.study.authenticationauthorization.config.app;

import br.com.study.authenticationauthorization.app.port.out.CourseRepository;
import br.com.study.authenticationauthorization.app.port.out.AccessPolicy;
import br.com.study.authenticationauthorization.app.usecase.createCourse.CreateCourseInteractor;
import br.com.study.authenticationauthorization.app.usecase.searchCourse.SearchCourseInteractor;
import br.com.study.authenticationauthorization.domain.service.CourseCalculateService;
import br.com.study.authenticationauthorization.domain.service.impl.CharCourseCalculateService;
import br.com.study.authenticationauthorization.adapter.persistence.CourseRepositoryImpl;
import br.com.study.authenticationauthorization.adapter.security.AccessPolicyImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GeneralConfig {

    @Bean
    public AccessPolicy currentUser() {
        return new AccessPolicyImpl();
    }

    @Bean
    public CourseRepository courseRepository() {
        return new CourseRepositoryImpl();
    }

    @Bean
    public CourseCalculateService calculateService() {
        return new CharCourseCalculateService();
    }

    @Bean
    public br.com.study.authenticationauthorization.app.port.in.SearchCourseUseCase searchCourseUseCase(CourseRepository courseRepository,
                                                                                                        CourseCalculateService courseCalculateService,
                                                                                                        AccessPolicy accessPolicy) {
        return new SearchCourseInteractor(courseRepository, courseCalculateService, accessPolicy);
    }

    @Bean
    public br.com.study.authenticationauthorization.app.port.in.CreateCourseUseCase createCourseUseCase(CourseRepository courseRepository) {
        return new CreateCourseInteractor(courseRepository);
    }


}
