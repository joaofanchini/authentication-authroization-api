package br.com.study.authenticationauthorization.domain.exception;

public class DuplicateCourseNameException extends RuntimeException {
    public DuplicateCourseNameException(String name) {
        super("Course name already exists: " + name);
    }
}
