package br.com.study.authenticationauthorization.adapter.persistence;

import br.com.study.authenticationauthorization.app.port.out.CourseRepository;
import br.com.study.authenticationauthorization.domain.model.Course;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CourseRepositoryImpl implements CourseRepository {

    private final Map<String, Course> courses = new ConcurrentHashMap<>();

    public CourseRepositoryImpl() {
        courses.put("1", new Course("1", "Curso 1"));
    }

    @Override
    public Course save(Course course) {
        courses.put(course.getId(), course);
        return course;
    }

    @Override
    public Collection<Course> findAll() {
        return courses.values();
    }

    @Override
    public boolean existsByName(String name) {
        return courses.values().stream().anyMatch(c -> c.getName().equals(name));
    }
}
