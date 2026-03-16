package com.softwaretesting.domain;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульные тесты для класса Location
 */
@DisplayName("тесты класса Location")
class LocationTest {

    @Test
    @DisplayName("создание локации с именем и описанием")
    void testCreateLocationWithNameAndDescription() {
        Location location = new Location("Мостик", "Главный мостик корабля");
        
        assertEquals("Мостик", location.getName());
        assertEquals("Главный мостик корабля", location.getDescription());
    }

    @Test
    @DisplayName("создание локации только с именем")
    void testCreateLocationWithNameOnly() {
        Location location = new Location("Каюта");
        
        assertEquals("Каюта", location.getName());
        assertEquals("", location.getDescription());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("создание локации с невалидным именем (исключение)")
    void testCreateLocationWithInvalidName(String invalidName) {
        assertThrows(IllegalArgumentException.class, () -> {
            new Location(invalidName);
        });
    }

    @ParameterizedTest
    @CsvSource({
        "Мостик, Главный мостик корабля",
        "Каюта, Личная каюта экипажа",
        "Лаборатория, Научная лаборатория",
        "Столовая, Место для приёма пищи"
    })
    @DisplayName("создание различных локаций")
    void testCreateVariousLocations(String name, String description) {
        Location location = new Location(name, description);
        
        assertNotNull(location);
        assertEquals(name, location.getName());
        assertEquals(description, location.getDescription());
    }

    @Test
    @DisplayName("локации с одинаковым именем должны быть равны")
    void testLocationsWithSameNameAreEqual() {
        Location loc1 = new Location("Мостик", "Описание 1");
        Location loc2 = new Location("Мостик", "Описание 2");
        
        assertEquals(loc1, loc2);
    }

    @Test
    @DisplayName("локации с разными именами не должны быть равны")
    void testLocationsWithDifferentNamesAreNotEqual() {
        Location loc1 = new Location("Мостик");
        Location loc2 = new Location("Каюта");
        
        assertNotEquals(loc1, loc2);
    }

    @Test
    @DisplayName("hashCode должен быть одинаковым для локаций с одинаковым именем")
    void testHashCodeConsistency() {
        Location loc1 = new Location("Мостик");
        Location loc2 = new Location("Мостик");
        
        assertEquals(loc1.hashCode(), loc2.hashCode());
    }

    @Test
    @DisplayName("toString возвращает правильное представление")
    void testToString() {
        Location location = new Location("Мостик");
        String result = location.toString();
        
        assertTrue(result.contains("Мостик"));
        assertTrue(result.contains("Location"));
    }

    @Nested
    @DisplayName("тесты сравнения локаций")
    class LocationComparisonTests {
        
        @Test
        @DisplayName("локация равна самой себе")
        void testLocationEqualsItself() {
            Location location = new Location("Мостик");
            assertEquals(location, location);
        }

        @Test
        @DisplayName("локация не равна null")
        void testLocationNotEqualsNull() {
            Location location = new Location("Мостик");
            assertNotEquals(location, null);
        }

        @Test
        @DisplayName("локация не равна объекту другого класса")
        void testLocationNotEqualsOtherClass() {
            Location location = new Location("Мостик");
            assertNotEquals(location, "Мостик");
        }
    }
}
