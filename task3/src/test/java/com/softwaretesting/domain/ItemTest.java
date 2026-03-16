package com.softwaretesting.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульные тесты для классов Item и ItemType
 */
@DisplayName("тесты класса Item")
class ItemTest {

    @Test
    @DisplayName("создание предмета с валидными данными")
    void testCreateItemWithValidData() {
        Item item = new Item("Путеводитель по Галактике", ItemType.BOOK);
        
        assertNotNull(item);
        assertEquals("Путеводитель по Галактике", item.getName());
        assertEquals(ItemType.BOOK, item.getType());
    }

    @Test
    @DisplayName("создание предмета с null именем (исключение)")
    void testCreateItemWithNullName() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Item(null, ItemType.BOOK);
        });
        
        assertEquals("Название предмета не может быть пустым", exception.getMessage());
    }

    @Test
    @DisplayName("создание предмета с пустым именем (исключение)")
    void testCreateItemWithEmptyName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Item("", ItemType.BOOK);
        });
    }

    @Test
    @DisplayName("создание предмета с null типом (исключение)")
    void testCreateItemWithNullType() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Item("Книга", null);
        });
        
        assertEquals("Тип предмета не может быть null", exception.getMessage());
    }

    @Test
    @DisplayName("предметы с одинаковым именем и типом равны")
    void testItemsWithSameNameAndTypeAreEqual() {
        Item item1 = new Item("Путеводитель", ItemType.BOOK);
        Item item2 = new Item("Путеводитель", ItemType.BOOK);
        
        assertEquals(item1, item2);
    }

    @Test
    @DisplayName("предметы с разными именами не равны")
    void testItemsWithDifferentNamesAreNotEqual() {
        Item item1 = new Item("Путеводитель", ItemType.BOOK);
        Item item2 = new Item("Пальма", ItemType.PLANT);
        
        assertNotEquals(item1, item2);
    }

    @Test
    @DisplayName("предметы с одинаковым именем но разным типом не равны")
    void testItemsWithSameNameButDifferentTypesAreNotEqual() {
        Item item1 = new Item("Предмет", ItemType.BOOK);
        Item item2 = new Item("Предмет", ItemType.DRINK);
        
        assertNotEquals(item1, item2);
    }

    @ParameterizedTest
    @EnumSource(ItemType.class)
    @DisplayName("создание предметов всех типов")
    void testCreateItemsOfAllTypes(ItemType type) {
        Item item = new Item("предмет", type);
        
        assertNotNull(item);
        assertEquals(type, item.getType());
    }

    @Test
    @DisplayName("ItemType имеет корректные отображаемые имена")
    void testItemTypeDisplayNames() {
        assertEquals("книга", ItemType.BOOK.getDisplayName());
        assertEquals("напиток", ItemType.DRINK.getDisplayName());
        assertEquals("растение", ItemType.PLANT.getDisplayName());
        assertEquals("мебель", ItemType.FURNITURE.getDisplayName());
    }

    @Test
    @DisplayName("у одинаковых предметов одинаковый hashCode")
    void testHashCodeConsistency() {
        Item item1 = new Item("Бульк-бластер", ItemType.DRINK);
        Item item2 = new Item("Бульк-бластер", ItemType.DRINK);
        
        assertEquals(item1.hashCode(), item2.hashCode());
    }

    @Test
    @DisplayName("toString возвращает правильное представление")
    void testToString() {
        Item item = new Item("Пальма", ItemType.PLANT);
        String result = item.toString();
        
        assertTrue(result.contains("Пальма"));
        assertTrue(result.contains("PLANT"));
    }
}
