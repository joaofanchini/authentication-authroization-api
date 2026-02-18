package br.com.study.authenticationauthorization.domain.service;

import br.com.study.authenticationauthorization.domain.model.Course;

import java.math.BigDecimal;

public interface CourseCalculateService {
    BigDecimal calculateCourse(Course course);
}
