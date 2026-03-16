package com.softwaretesting.domain;

import java.util.Objects;

/**
 * Персонаж в предметной области
 */
public class Character {
    private final String name;
    private Location currentLocation;
    private Activity currentActivity;

    public Character(String name, Location location) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя персонажа не может быть пустым");
        }
        this.name = name;
        this.currentLocation = location;
    }

    public String getName() {
        return name;
    }

    public Location getCurrentLocation() {
        return currentLocation;
    }

    public Activity getCurrentActivity() {
        return currentActivity;
    }

    public void moveTo(Location newLocation) {
        if (newLocation == null) {
            throw new IllegalArgumentException("Локация не может быть null");
        }
        this.currentLocation = newLocation;
    }

    public void performActivity(Activity activity) {
        this.currentActivity = activity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Character character = (Character) o;
        return Objects.equals(name, character.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "Character{name='" + name + "', location=" + currentLocation + "}";
    }
}
