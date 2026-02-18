package br.com.study.authenticationauthorization.domain.service.impl;

import br.com.study.authenticationauthorization.domain.model.Course;
import br.com.study.authenticationauthorization.domain.service.CourseCalculateService;

import java.math.BigDecimal;

public class CharCourseCalculateService implements CourseCalculateService {
    public BigDecimal calculateCourse(Course course) {
        char initialChar = course.getName().charAt(0);
        return BigDecimal.valueOf(initialChar * 10);
    }
}
