package com.softwaretesting.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульные тесты для классов Activity и ActivityType
 */
@DisplayName("тесты класса Activity")
class ActivityTest {

    @Test
    @DisplayName("создание активности с предметом")
    void testCreateActivityWithItem() {
        Item book = new Item("Путеводитель по Галактике", ItemType.BOOK);
        Activity activity = new Activity("читает путеводитель", ActivityType.READING, book);
        
        assertEquals("читает путеводитель", activity.getDescription());
        assertEquals(ActivityType.READING, activity.getType());
        assertEquals(book, activity.getRelatedItem());
        assertTrue(activity.hasRelatedItem());
    }

    @Test
    @DisplayName("создание активности без предмета")
    void testCreateActivityWithoutItem() {
        Activity activity = new Activity("обсуждает жизнь", ActivityType.DISCUSSING);
        
        assertEquals("обсуждает жизнь", activity.getDescription());
        assertEquals(ActivityType.DISCUSSING, activity.getType());
        assertNull(activity.getRelatedItem());
        assertFalse(activity.hasRelatedItem());
    }

    @Test
    @DisplayName("создание активности с пустым описанием (исключение)")
    void testCreateActivityWithEmptyDescription() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Activity("", ActivityType.DRINKING);
        });
    }

    @Test
    @DisplayName("создание активности с null описанием (исключение)")
    void testCreateActivityWithNullDescription() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Activity(null, ActivityType.DRINKING);
        });
    }

    @Test
    @DisplayName("активности с одинаковым описанием и типом равны")
    void testActivitiesWithSameDescriptionAndTypeAreEqual() {
        Activity act1 = new Activity("пьет напиток", ActivityType.DRINKING);
        Activity act2 = new Activity("пьет напиток", ActivityType.DRINKING);
        
        assertEquals(act1, act2);
    }

    @Test
    @DisplayName("активности с разными описаниями не равны")
    void testActivitiesWithDifferentDescriptionsAreNotEqual() {
        Activity act1 = new Activity("пьет напиток", ActivityType.DRINKING);
        Activity act2 = new Activity("читает книгу", ActivityType.READING);
        
        assertNotEquals(act1, act2);
    }

    @ParameterizedTest
    @EnumSource(ActivityType.class)
    @DisplayName("проверка всех типов активностей")
    void testAllActivityTypes(ActivityType type) {
        Activity activity = new Activity("активность", type);
        
        assertNotNull(activity);
        assertEquals(type, activity.getType());
    }

    @Test
    @DisplayName("ActivityType имеет корректные отображаемые имена")
    void testActivityTypeDisplayNames() {
        assertEquals("пьет", ActivityType.DRINKING.getDisplayName());
        assertEquals("читает", ActivityType.READING.getDisplayName());
        assertEquals("обсуждает", ActivityType.DISCUSSING.getDisplayName());
        assertEquals("отдыхает", ActivityType.RESTING.getDisplayName());
        assertEquals("управляет кораблем", ActivityType.PILOTING.getDisplayName());
    }

    @Test
    @DisplayName("проверка количества типов активностей")
    void testActivityTypeCount() {
        ActivityType[] types = ActivityType.values();
        assertEquals(6, types.length);
    }

    @Test
    @DisplayName("toString возвращает корректное представление")
    void testToString() {
        Activity activity = new Activity("пьет бульк-бластер", ActivityType.DRINKING);
        String result = activity.toString();
        
        assertTrue(result.contains("пьет бульк-бластер"));
        assertTrue(result.contains("DRINKING"));
    }
}
