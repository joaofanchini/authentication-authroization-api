package br.com.study.authenticationauthorization.app.usecase.createCourse.model;

public class CreateCourseCommandModel {
    private final String id;
    private final String name;

    public CreateCourseCommandModel(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
