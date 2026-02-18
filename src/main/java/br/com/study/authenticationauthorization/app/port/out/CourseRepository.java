package br.com.study.authenticationauthorization.app.port.out;

import br.com.study.authenticationauthorization.domain.model.Course;
import java.util.Collection;

public interface CourseRepository {
    Course save(Course course);
    Collection<Course> findAll();
    boolean existsByName(String name);
}
