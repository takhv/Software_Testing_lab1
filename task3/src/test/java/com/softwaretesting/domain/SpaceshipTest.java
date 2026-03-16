package com.softwaretesting.domain;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульные тесты для класса Spaceship
 */
@DisplayName("тесты класса Spaceship")
class SpaceshipTest {

    private Spaceship spaceship;
    private Location bridge;
    private Location cabin;
    private Location ugolok;
    private Character zaphod;
    private Character arthur;
    private Character ford;
    private Character trillian;
    @BeforeEach
    void setUp() {
        spaceship = new Spaceship("Золотое Сердце");
        bridge = new Location("Мостик");
        cabin = new Location("Каюта");
        ugolok = new Location("Уголок");
        zaphod = new Character("Зафод", bridge);
        arthur = new Character("Артур", cabin);
        ford = new Character("Форд", ugolok);
        trillian = new Character("Триллиан", ugolok);
    }

    @Test
    @DisplayName("создание корабля с валидным именем")
    void testCreateSpaceshipWithValidName() {
        assertNotNull(spaceship);
        assertEquals("Золотое Сердце", spaceship.getName());
        assertEquals(0, spaceship.getCrewSize());
        assertEquals(0.0, spaceship.getDistanceTraveled());
    }

    @Test
    @DisplayName("создание корабля с пустым именем (исключение)")
    void testCreateSpaceshipWithEmptyName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Spaceship("");
        });
    }

    @Test
    @DisplayName("добавление члена экипажа")
    void testAddCrewMember() {
        spaceship.addCrewMember(zaphod);
        
        assertEquals(1, spaceship.getCrewSize());
        assertTrue(spaceship.hasCrewMember("Зафод"));
        assertTrue(spaceship.getCrew().contains(zaphod));
    }

    @Test
    @DisplayName("добавление нескольких членов экипажа")
    void testAddMultipleCrewMembers() {
        spaceship.addCrewMember(zaphod);
        spaceship.addCrewMember(arthur);
        
        assertEquals(2, spaceship.getCrewSize());
        assertTrue(spaceship.hasCrewMember("Зафод"));
        assertTrue(spaceship.hasCrewMember("Артур"));
    }

    @Test
    @DisplayName("добавление null члена экипажа (исключение)")
    void testAddNullCrewMemberThrowsException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            spaceship.addCrewMember(null);
        });
        
        assertEquals("Персонаж не может быть null", exception.getMessage());
    }

    @Test
    @DisplayName("добавление дубликата члена экипажа (исключение)")
    void testAddDuplicateCrewMemberThrowsException() {
        spaceship.addCrewMember(zaphod);
        
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            spaceship.addCrewMember(zaphod);
        });
        
        assertEquals("Персонаж уже в команде", exception.getMessage());
    }

    @Test
    @DisplayName("удаление члена экипажа")
    void testRemoveCrewMember() {
        spaceship.addCrewMember(zaphod);
        spaceship.addCrewMember(arthur);
        
        spaceship.removeCrewMember(zaphod);
        
        assertEquals(1, spaceship.getCrewSize());
        assertFalse(spaceship.hasCrewMember("Зафод"));
        assertTrue(spaceship.hasCrewMember("Артур"));
    }

    @Test
    @DisplayName("удаление несуществующего члена экипажа (исключение)")
    void testRemoveNonExistentCrewMemberThrowsException() {
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            spaceship.removeCrewMember(zaphod);
        });
        
        assertEquals("Персонаж не найден в команде", exception.getMessage());
    }

    @Test
    @DisplayName("добавление локации на корабль")
    void testAddLocation() {
        spaceship.addLocation(bridge);
        
        assertEquals(1, spaceship.getLocations().size());
        assertTrue(spaceship.getLocations().contains(bridge));
    }

    @Test
    @DisplayName("добавление нескольких локаций")
    void testAddMultipleLocations() {
        spaceship.addLocation(bridge);
        spaceship.addLocation(cabin);
        
        assertEquals(2, spaceship.getLocations().size());
    }

    @Test
    @DisplayName("добавление null локации (исключение)")
    void testAddNullLocationThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            spaceship.addLocation(null);
        });
    }

    @Test
    @DisplayName("добавление дубликата локации (исключение)")
    void testAddDuplicateLocationThrowsException() {
        spaceship.addLocation(bridge);
        
        assertThrows(IllegalStateException.class, () -> {
            spaceship.addLocation(bridge);
        });
    }

    @Test
    @DisplayName("путешествие на положительное расстояние")
    void testTravelPositiveDistance() {
        spaceship.travel(100.5);
        
        assertEquals(100.5, spaceship.getDistanceTraveled());
    }

    @Test
    @DisplayName("путешествие на ноль световых лет")
    void testTravelZeroDistance() {
        spaceship.travel(0);
        
        assertEquals(0.0, spaceship.getDistanceTraveled());
    }

    @Test
    @DisplayName("сумма расстояний за путешествия")
    void testTravelAccumulatesDistance() {
        spaceship.travel(50.0);
        spaceship.travel(30.5);
        spaceship.travel(19.5);
        
        assertEquals(100.0, spaceship.getDistanceTraveled(), 0.0001);
    }

    @Test
    @DisplayName("путешествие на отрицательное расстояние (исключение)")
    void testTravelNegativeDistanceThrowsException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            spaceship.travel(-10.0);
        });
        
        assertEquals("Расстояние не может быть отрицательным", exception.getMessage());
    }

    @Test
    @DisplayName("список экипажа неизменяемый")
    void testCrewListIsUnmodifiable() {
        spaceship.addCrewMember(zaphod);
        
        assertThrows(UnsupportedOperationException.class, () -> {
            spaceship.getCrew().add(arthur);
        });
    }

    @Test
    @DisplayName("список локаций неизменяемый")
    void testLocationsListIsUnmodifiable() {
        spaceship.addLocation(bridge);
        
        assertThrows(UnsupportedOperationException.class, () -> {
            spaceship.getLocations().add(cabin);
        });
    }

    @Test
    @DisplayName("корабли с одинаковым именем равны")
    void testSpaceshipsWithSameNameAreEqual() {
        Spaceship ship1 = new Spaceship("Золотое Сердце");
        Spaceship ship2 = new Spaceship("Золотое Сердце");
        
        assertEquals(ship1, ship2);
    }

    @Test
    @DisplayName("toString возвращает правильное представление")
    void testToString() {
        spaceship.addCrewMember(zaphod);
        spaceship.travel(50.0);
        
        String result = spaceship.toString();
        
        assertTrue(result.contains("Золотое Сердце"));
        assertTrue(result.contains("1"));
        assertTrue(result.contains("50"));
    }

    @Nested
    @DisplayName("интеграционные тесты корабля и экипажа")
    class SpaceshipIntegrationTests {
        
        @Test
        @DisplayName("полный сценарий работы корабля")
        void testFullSpaceshipScenario() {

            spaceship.addLocation(bridge);
            spaceship.addLocation(cabin);
            spaceship.addLocation(ugolok);
            
            spaceship.addCrewMember(zaphod);
            spaceship.addCrewMember(arthur);
            spaceship.addCrewMember(ford);
            spaceship.addCrewMember(trillian);
            
            Item drink = new Item("Пангалактический бульк-бластер", ItemType.DRINK);
            Activity drinking = new Activity("вправляет мозги бульк-бластером под пальмой", ActivityType.DRINKING, drink);
            zaphod.performActivity(drinking);
            
            Item book = new Item("Путеводитель по Галактике для автостопщиков", ItemType.BOOK);
            Activity reading = new Activity("лежит у себя в каюте и листает путеводитель", ActivityType.READING, book);
            arthur.performActivity(reading);
            Activity realize = new Activity("рассудил", ActivityType.REALIZING);
            Activity meeting = new Activity("знакомиться с обычаями", ActivityType.DISCUSSING);
            arthur.performActivity(realize);
            arthur.performActivity(meeting);

            Activity discussing = new Activity("обсуждает жизнь в уголке", ActivityType.DISCUSSING);
            ford.performActivity(discussing);
            trillian.performActivity(discussing);
            
            spaceship.travel(1000.0);
            
            assertEquals(4, spaceship.getCrewSize());
            assertEquals(3, spaceship.getLocations().size());
            assertEquals(1000.0, spaceship.getDistanceTraveled());
            assertEquals(drinking, zaphod.getCurrentActivity());
            assertTrue(zaphod.getCurrentActivity().hasRelatedItem());
            assertFalse(arthur.getCurrentActivity().hasRelatedItem());
            assertEquals(meeting, arthur.getCurrentActivity());
            assertEquals(ford.getCurrentActivity(), trillian.getCurrentActivity());
            assertEquals(ford.getCurrentLocation(), trillian.getCurrentLocation());
        }
    }

    @AfterEach
    void tearDown() {
        spaceship = null;
        bridge = null;
        cabin = null;
        ugolok = null;
        zaphod = null;
        arthur = null;
        ford = null;
        trillian = null;
    }
}
