package com.softwaretesting.domain;

import java.util.Objects;

/**
 * Локация на космическом корабле
 */
public class Location {
    private final String name;
    private final String description;

    public Location(String name, String description) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название локации не может быть пустым");
        }
        this.name = name;
        this.description = description;
    }

    public Location(String name) {
        this(name, "");
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Location location = (Location) o;
        return Objects.equals(name, location.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "Location{name='" + name + "'}";
    }
}
