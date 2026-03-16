package com.softwaretesting.domain;

import java.util.Objects;

/**
 * Действие, которое выполняет персонаж
 */
public class Activity {
    private final String description;
    private final ActivityType type;
    private final Item relatedItem;

    public Activity(String description, ActivityType type, Item relatedItem) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Описание активности не может быть пустым");
        }
        this.description = description;
        this.type = type;
        this.relatedItem = relatedItem;
    }

    public Activity(String description, ActivityType type) {
        this(description, type, null);
    }

    public String getDescription() {
        return description;
    }

    public ActivityType getType() {
        return type;
    }

    public Item getRelatedItem() {
        return relatedItem;
    }

    public boolean hasRelatedItem() {
        return relatedItem != null;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Activity activity = (Activity) o;
        return Objects.equals(description, activity.description) && 
               type == activity.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, type);
    }

    @Override
    public String toString() {
        return "Activity{description='" + description + "', type=" + type + "}";
    }
}
