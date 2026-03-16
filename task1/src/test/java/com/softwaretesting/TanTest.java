package com.softwaretesting;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import com.softwaretesting.trigonometry.Tan;

import org.junit.jupiter.params.provider.CsvSource;


// т.к. тангенс периодичен, то tg(x + pi*k) = tg(x)
@DisplayName("tg(x) tests")
public class TanTest {

    @Nested
    @DisplayName("эквивалентные классы")
    class EquivalenceClassTests {
        
        @Test
        @DisplayName("класс 1: x = 0")
        void testZero() {
            assertEquals(0.0, Tan.tan(0, 5), 1e-10);
        }

        @Test
        @DisplayName("класс 2: 0 < x < 0.5")
        void testSmallPositive() {
            double expected = 0.202710035509; 
            double actual = Tan.tan(0.2, 5);
            assertEquals(expected, actual, 1e-3);
        }

        @Test
        @DisplayName("класс 3: 0.5 <= x < 1")
        void testMediumPositive() {
            double expected = 0.842288380463;
            double actual = Tan.tan(0.7, 5);
            assertEquals(expected, actual, 1e-2);
        }

        @Test
        @DisplayName("класс 4: -0.5 < x < 0")
        void testSmallNegative() {
            double expected = -0.202710035509;
            double actual = Tan.tan(-0.2, 5);
            assertEquals(expected, actual, 1e-3);
        }

        @Test
        @DisplayName("класс 5: -1 < x <= -0.5")
        void testMediumNegative() {
            double expected = -0.842288380463;
            double actual = Tan.tan(-0.7, 5);
            assertEquals(expected, actual, 1e-3);
        }

        @ParameterizedTest
        @CsvSource({
            "0.1, 1, 0.01, 0.100335097184",
            "0.1, 5, 0.001, 0.100335097184",
            "0.5, 3, 0.01, 0.546302489844",
            "1.0, 5, 0.1, 1.557407724654"
        })
        @DisplayName("x и terms с ожидаемой точностью")
        void testCombinations(double x, int terms, double tolerance, double tanX) {
            double expected = tanX;
            double actual = Tan.tan(x, terms);
            assertEquals(expected, actual, tolerance);
        }
    }

    @Nested
    @DisplayName("граничные значения")
    class BoundaryValueTests {

        @Test
        @DisplayName("левая граница: x за пределами области (x < -pi/2)")
        void testBeyondNegativeBoundary() {
            assertThrows(IllegalArgumentException.class,
                    () -> Tan.tan(-Math.PI / 2 - 0.1, 5));
        }

        @Test
        @DisplayName("левая граница: x ровно на -pi/2 (исключение)")
        void testExactlyAtNegativeBoundary() {
            assertThrows(IllegalArgumentException.class,
                    () -> Tan.tan(-Math.PI / 2, 5));
        }

        @Test
        @DisplayName("левая граница: x близко к -pi/2 (справа)")
        void testNearNegativeBoundary() {
            double x = -Math.PI/2 + 0.01;
            double expected = -99.9963986873;
            double actual = Tan.tan(x, 5);
            assertEquals(expected, actual, 100.0);
        }
        
        @Test
        @DisplayName("правая граница: x близко к +pi/2 (слева)")
        void testNearPositiveBoundary() {
            double x = Math.PI/2 - 0.01;
            double expected = 99.9963986873;
            double actual = Tan.tan(x, 5);
            assertEquals(expected, actual, 100.0);
        }

        @Test
        @DisplayName("правая граница: x ровно на +pi/2 (исключение)")
        void testExactlyAtPositiveBoundary() {
            assertThrows(IllegalArgumentException.class,
                    () -> Tan.tan(Math.PI / 2, 5));
        }

        @Test
        @DisplayName("правая граница: x за пределами области (x > pi/2)")
        void testBeyondPositiveBoundary() {
            assertThrows(IllegalArgumentException.class,
                    () -> Tan.tan(Math.PI / 2 + 0.1, 5));
        }
    }


    @Nested
    @DisplayName("разложение в ряд")
    class TaylorSeriesTests {
        
        @Test
        @DisplayName("1 член ряда: tg(x) = x")
        void testOneTerm() {
            double x = 0.1;
            double expected = x;
            double actual = Tan.tan(x, 1);
            assertEquals(expected, actual, 1e-10);
        }

        @Test
        @DisplayName("2 члена ряда: tg(x) = x + x^3/3")
        void testTwoTerms() {
            double x = 0.1;
            double expected = x + Math.pow(x, 3) / 3.0;
            double actual = Tan.tan(x, 2);
            assertEquals(expected, actual, 1e-10);
        }

        @Test
        @DisplayName("точность зависит от количества членов ряда")
        void testAccuracyGrowth() {
            double x = 0.7;
            double real = 0.842288380463;
            
            double error1 = Math.abs(Tan.tan(x, 1) - real);
            double error2 = Math.abs(Tan.tan(x, 2) - real);
            double error3 = Math.abs(Tan.tan(x, 3) - real);
            double error5 = Math.abs(Tan.tan(x, 5) - real);

            assertTrue(error2 < error1);
            assertTrue(error3 < error2);
            assertTrue(error5 < error3);
        }

        @ParameterizedTest
        @ValueSource(ints = {1, 2, 3, 4, 5})
        @DisplayName("работает с разным количеством членов ряда")
        void testDifferentTermCounts(int terms) {
            double x = 0.3;
            assertDoesNotThrow(() -> Tan.tan(x, terms));
        }
    }

    
    @Nested
    @DisplayName("негативные тесты")
    class NegativeTests {
        
        @Test
        @DisplayName("terms = 0")
        void testZeroTerms() {
            assertThrows(IllegalArgumentException.class,
                    () -> Tan.tan(0.5, 0));
        }

        @Test
        @DisplayName("terms < 0")
        void testNegativeTerms() {
            assertThrows(IllegalArgumentException.class,
                    () -> Tan.tan(0.5, -1));
        }

        @ParameterizedTest
        @ValueSource(doubles = {Math.PI/2, -Math.PI/2, Math.PI, -Math.PI})
        @DisplayName("разные значения x вне области сходимости")
        void testOutOfConvergenceArea(double x) {
            assertThrows(IllegalArgumentException.class,
                    () -> Tan.tan(x, 5));
        }
    }

    @Test
    @DisplayName("свойство нечетности: tg(-x) = -tg(x)")
    void testOddFunction() {
        double x = 0.5;
        double tanX = Tan.tan(x, 5);
        double tanNegX = Tan.tan(-x, 5);
        assertEquals(-tanX, tanNegX, 1e-10);
    }
}
