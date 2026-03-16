package com.softwaretesting.domain;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульные тесты для класса Character
 */
@DisplayName("тесты класса Character")
class CharacterTest {

    private Location bridge;
    private Location cabin;

    @BeforeEach
    void setUp() {
        bridge = new Location("Мостик", "Главный мостик корабля");
        cabin = new Location("Каюта", "Личная каюта");
    }

    @Test
    @DisplayName("создание персонажа с валидными данными")
    void testCreateCharacterWithValidData() {
        Character character = new Character("Зафод", bridge);
        
        assertNotNull(character);
        assertEquals("Зафод", character.getName());
        assertEquals(bridge, character.getCurrentLocation());
        assertNull(character.getCurrentActivity());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t", "\n"})
    @DisplayName("создание персонажа с невалидным именем (исключение)")
    void testCreateCharacterWithInvalidName(String invalidName) {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Character(invalidName, bridge);
        });
        
        assertEquals("Имя персонажа не может быть пустым", exception.getMessage());
    }

    @Test
    @DisplayName("перемещение персонажа в новую локацию")
    void testMoveCharacterToNewLocation() {
        Character character = new Character("Артур", cabin);
        
        character.moveTo(bridge);
        
        assertEquals(bridge, character.getCurrentLocation());
    }

    @Test
    @DisplayName("перемещение персонажа в null локацию (исключение)")
    void testMoveToNullLocationThrowsException() {
        Character character = new Character("Форд", bridge);
        
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            character.moveTo(null);
        });
        
        assertEquals("Локация не может быть null", exception.getMessage());
    }

    @Test
    @DisplayName("персонаж может выполнять активность")
    void testPerformActivity() {
        Character character = new Character("Триллиан", bridge);
        Activity discussion = new Activity("Обсуждает жизнь", ActivityType.DISCUSSING);
        
        character.performActivity(discussion);
        
        assertEquals(discussion, character.getCurrentActivity());
    }

    @Test
    @DisplayName("персонажи с одинаковым именем должны быть равны")
    void testCharactersWithSameNameAreEqual() {
        Character char1 = new Character("Зафод", bridge);
        Character char2 = new Character("Зафод", cabin);
        
        assertEquals(char1, char2);
    }

    @Test
    @DisplayName("персонажи с разными именами не должны быть равны")
    void testCharactersWithDifferentNamesAreNotEqual() {
        Character char1 = new Character("Зафод", bridge);
        Character char2 = new Character("Артур", bridge);
        
        assertNotEquals(char1, char2);
    }

    @Test
    @DisplayName("персонажи с одинаковым именем должны иметь одинаковый hashCode")
    void testHashCodeConsistency() {
        Character char1 = new Character("Форд", bridge);
        Character char2 = new Character("Форд", cabin);
        
        assertEquals(char1.hashCode(), char2.hashCode());
    }

    @Test
    @DisplayName("toString возвращает правильное представление")
    void testToString() {
        Character character = new Character("Зафод", bridge);
        String result = character.toString();
        
        assertTrue(result.contains("Зафод"));
        assertTrue(result.contains("Character"));
    }

    @AfterEach
    void tearDown() {
        bridge = null;
        cabin = null;
    }
}
