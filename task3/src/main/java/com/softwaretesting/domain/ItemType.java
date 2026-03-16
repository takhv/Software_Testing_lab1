package com.softwaretesting.domain;

/**
 * Типы предметов
 */
public enum ItemType {
    BOOK("книга"),
    DRINK("напиток"),
    PLANT("растение"),
    FURNITURE("мебель");

    private final String displayName;

    ItemType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
