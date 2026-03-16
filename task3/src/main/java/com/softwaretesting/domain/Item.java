package com.softwaretesting.domain;

import java.util.Objects;

/**
 * Предмет в предметной области
 */
public class Item {
    private final String name;
    private final ItemType type;

    public Item(String name, ItemType type) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название предмета не может быть пустым");
        }
        if (type == null) {
            throw new IllegalArgumentException("Тип предмета не может быть null");
        }
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public ItemType getType() {
        return type;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Item item = (Item) o;
        return Objects.equals(name, item.name) && type == item.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, type);
    }

    @Override
    public String toString() {
        return "Item{name='" + name + "', type=" + type + "}";
    }
}
