package br.com.study.authenticationauthorization.domain.model;

import java.util.Locale;
import java.util.Objects;

public class Course {

    private final String id;
    private final String name;

    public Course(String id, String name) {
        this.id = Objects.requireNonNull(id, "id is required");

        String normalizedName = Objects.requireNonNull(name, "name is required").trim();
        if (normalizedName.isBlank()) {
            throw new IllegalArgumentException("name is required");
        }

        this.name = normalizedName.toUpperCase(Locale.ROOT);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

}
