package br.com.study.authenticationauthorization.app.model.course;

import java.math.BigDecimal;

public class CourseOutputModel {

    private final String id;
    private final String name;
    private BigDecimal value;

    public CourseOutputModel(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getValue() {
        return value;
    }

    public void setValue(BigDecimal value) {
        this.value = value;
    }
}
