package com.softwaretesting.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Космический корабль "Золотое Сердце"
 */
public class Spaceship {
    private final String name;
    private final List<Character> crew;
    private final List<Location> locations;
    private double distanceTraveled;

    public Spaceship(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название корабля не может быть пустым");
        }
        this.name = name;
        this.crew = new ArrayList<>();
        this.locations = new ArrayList<>();
        this.distanceTraveled = 0.0;
    }

    public String getName() {
        return name;
    }

    public List<Character> getCrew() {
        return Collections.unmodifiableList(crew);
    }

    public List<Location> getLocations() {
        return Collections.unmodifiableList(locations);
    }

    public double getDistanceTraveled() {
        return distanceTraveled;
    }

    public void addCrewMember(Character character) {
        if (character == null) {
            throw new IllegalArgumentException("Персонаж не может быть null");
        }
        if (crew.contains(character)) {
            throw new IllegalStateException("Персонаж уже в команде");
        }
        crew.add(character);
    }

    public void removeCrewMember(Character character) {
        if (!crew.contains(character)) {
            throw new IllegalStateException("Персонаж не найден в команде");
        }
        crew.remove(character);
    }

    public void addLocation(Location location) {
        if (location == null) {
            throw new IllegalArgumentException("Локация не может быть null");
        }
        if (locations.contains(location)) {
            throw new IllegalStateException("Локация уже добавлена");
        }
        locations.add(location);
    }

    public void travel(double lightYears) {
        if (lightYears < 0) {
            throw new IllegalArgumentException("Расстояние не может быть отрицательным");
        }
        this.distanceTraveled += lightYears;
    }

    public int getCrewSize() {
        return crew.size();
    }

    public boolean hasCrewMember(String characterName) {
        return crew.stream().anyMatch(c -> c.getName().equals(characterName));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Spaceship spaceship = (Spaceship) o;
        return Objects.equals(name, spaceship.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "Spaceship{name='" + name + "', crew=" + crew.size() + ", distance=" + distanceTraveled + "}";
    }
}
