package com.softwaretesting.mergesort;

import org.junit.jupiter.api.*;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


@DisplayName("модульные тесты алгоритма merge sort")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class MergeSortTest {
    
    private MergeSort sorter;
    
    @BeforeEach
    void setUp() {
        sorter = new MergeSort();
        sorter.enableTracking();
    }
    
    @AfterEach
    void tearDown() {
        sorter = null;
    }
    

    @Nested
    @DisplayName("тесты черного ящика")
    class BlackBoxTests {

        @Test
        @DisplayName("пустой массив")
        void testEmptyArray() {
            int[] input = {};
            int[] result = sorter.sort(input);
            
            assertArrayEquals(new int[]{}, result);
            assertTrue(MergeSort.isSorted(result));
        }
        
        @Test
        @DisplayName("массив из 1 элемента")
        void testSingleElement() {
            int[] input = {42};
            int[] result = sorter.sort(input);
            
            assertArrayEquals(new int[]{42}, result);
            assertTrue(MergeSort.isSorted(result));
        }
        
        @Test
        @DisplayName("отсортированный массив из 2 элементов")
        void testTwoElementsSorted() {
            int[] input = {1, 2};
            int[] result = sorter.sort(input);
            
            assertArrayEquals(new int[]{1, 2}, result);
            assertTrue(MergeSort.isSorted(result));
        }
        
        @Test
        @DisplayName("массив из 2 элементов (обратный порядок)")
        void testTwoElementsReversed() {
            int[] input = {2, 1};
            int[] result = sorter.sort(input);
            
            assertArrayEquals(new int[]{1, 2}, result);
            assertTrue(MergeSort.isSorted(result));
        }
        
        @Test
        @DisplayName("отсортированный массив")
        void testAlreadySorted() {
            int[] input = {1, 2, 3, 4, 5};
            int[] result = sorter.sort(input);
            
            assertArrayEquals(new int[]{1, 2, 3, 4, 5}, result);
            assertTrue(MergeSort.isSorted(result));
        }
        
        @Test
        @DisplayName("массив в обратном порядке")
        void testReverseSorted() {
            int[] input = {5, 4, 3, 2, 1};
            int[] result = sorter.sort(input);
            
            assertArrayEquals(new int[]{1, 2, 3, 4, 5}, result);
            assertTrue(MergeSort.isSorted(result));
        }
        
        @Test
        @DisplayName("массив с повторяющимися числами")
        void testDuplicateElements() {
            int[] input = {3, 1, 4, 1, 5, 9, 2, 6, 5, 3};
            int[] result = sorter.sort(input);
            
            assertArrayEquals(new int[]{1, 1, 2, 3, 3, 4, 5, 5, 6, 9}, result);
            assertTrue(MergeSort.isSorted(result));
        }
        
        @Test
        @DisplayName("массив с отрицательными числами")
        void testNegativeNumbers() {
            int[] input = {-5, 3, -1, 0, 2, -3};
            int[] result = sorter.sort(input);
            
            assertArrayEquals(new int[]{-5, -3, -1, 0, 2, 3}, result);
            assertTrue(MergeSort.isSorted(result));
        }
        
        @Test
        @DisplayName("массив из одинаковых чисел")
        void testAllSameElements() {
            int[] input = {7, 7, 7, 7, 7};
            int[] result = sorter.sort(input);
            
            assertArrayEquals(new int[]{7, 7, 7, 7, 7}, result);
            assertTrue(MergeSort.isSorted(result));
        }
        
        @Test
        @DisplayName("null вместо массива")
        void testNullArray() {
            assertThrows(IllegalArgumentException.class, () -> {
                sorter.sort(null);
            });
        }
        
        @Test
        @DisplayName("маленький массив")
        void testSmallArray() {
            int[] input = {3, 1, 2};
            int[] result = sorter.sort(input);
            
            assertArrayEquals(new int[]{1, 2, 3}, result);
            assertTrue(MergeSort.isSorted(result));
        }

        @Test
        @DisplayName("массив степеней двойки")
        void testTwoPowers() {
            int[] input = {8, 4, 2, 1};
            int[] result = sorter.sort(input);
            
            assertArrayEquals(new int[]{1, 2, 4, 8}, result);
            assertTrue(MergeSort.isSorted(result));
        }

        @Test
        @DisplayName("массив с большим диапазоном чисел")
        void testLargeRange() {
            int[] input = {100, -100, 50, -50, 0};
            int[] result = sorter.sort(input);
            
            assertArrayEquals(new int[]{-100, -50, 0, 50, 100}, result);
            assertTrue(MergeSort.isSorted(result));
        }
    }
    

    @Nested
    @DisplayName("тесты характерных точек")
    class WhiteBoxTests {
        
        @Test
        @DisplayName("трассировка массива [3, 1]")
        void testCheckpointTraceTwoElements() {
            int[] input = {3, 1};
            sorter.sort(input);
            
            List<String> trace = sorter.getTrace();
            List<String> expected = List.of("CP1", "CP3", "CP4", "CP2", "CP5", "CP2", "CP6", "CP7", "CP8", "CP10");
            
            System.out.println("\n=== трассировка для массива [3, 1] ===");
            for (int i = 0; i < trace.size(); i++) {
                System.out.println((i + 1) + ". " + trace.get(i));
            }
            
            assertIterableEquals(expected, trace);
        }
        
        @Test
        @DisplayName("трассировка массива [4, 2, 3, 1]")
        void testCheckpointTraceFourElements() {
            int[] input = {4, 2, 3, 1};
            sorter.sort(input);
            
            List<String> trace = sorter.getTrace();
            List<String> expected = List.of("CP1", "CP3", "CP4", 
                "CP3", "CP4", "CP2", "CP5", "CP2", "CP6", "CP7", "CP8", 
                "CP5", "CP3", "CP4", "CP2", "CP5", "CP2", "CP6", "CP7", 
                "CP8", "CP6", "CP7", "CP7", "CP7", "CP8", "CP10"
            );
            
            System.out.println("\n=== трассировка для массива [4, 2, 3, 1] ===");
            for (int i = 0; i < trace.size(); i++) {
                System.out.println((i + 1) + ". " + trace.get(i));
            }
            
            assertIterableEquals(expected, trace);
        }
        
        @Test
        @DisplayName("трассировка отсортированного массива [1, 2, 3]")
        void testCheckpointTraceSorted() {
            int[] input = {1, 2, 3};
            sorter.sort(input);
            
            List<String> trace = sorter.getTrace();
            List<String> expected = List.of("CP1", "CP3", "CP4", 
                "CP3", "CP4", "CP2", "CP5", "CP2", "CP6", "CP7", "CP9",
                "CP5", "CP2", "CP6", "CP7", "CP7", "CP9", "CP10"
            );
            
            System.out.println("\n=== трассировка для отсортированного массива [1, 2, 3] ===");
            for (int i = 0; i < trace.size(); i++) {
                System.out.println((i + 1) + ". " + trace.get(i));
            }
            
            assertIterableEquals(expected, trace);
        }
        
        @Test
        @DisplayName("трассировка массива со всеми характерными точками [5, 2, 4, 1, 3]")
        void testReferenceTrace() {
            int[] input = {5, 2, 4, 1, 3};
            int[] result = sorter.sort(input);
            
            List<String> trace = sorter.getTrace();
            List<String> expected = List.of("CP1", "CP3", "CP4", "CP3", 
                "CP4", "CP3", "CP4", "CP2", "CP5", "CP2", "CP6", "CP7", "CP8", 
                "CP5", "CP2", "CP6", "CP7", "CP7", "CP8", "CP5", "CP3", "CP4", 
                "CP2", "CP5", "CP2", "CP6", "CP7", "CP9", "CP6", "CP7", "CP7", 
                "CP7", "CP8", "CP10"
            );
            
            System.out.println("\n=== трассировка для массива со всеми характерными точками [5, 2, 4, 1, 3] ===");
            for (int i = 0; i < trace.size(); i++) {
                System.out.println((i + 1) + ". " + trace.get(i));
            }
            System.out.println("\nрезультат: " + Arrays.toString(result));
            
            assertArrayEquals(new int[]{1, 2, 3, 4, 5}, result);
            assertIterableEquals(expected, trace);
        }
    }

    
    @Nested
    @DisplayName("тесты механизма отслеживания")
    class TrackingMechanismTests {

        @Test
        @DisplayName("проверка отключения трассировки")
        void testDisableTracking() {
            sorter.disableTracking();
            sorter.sort(new int[]{3, 1, 2});
            
            List<String> trace = sorter.getTrace();
            assertTrue(trace.isEmpty());
        }
        
        @Test
        @DisplayName("проверка одинакового пути сортировки")
        void testDeterminism() {
            int[] input = {5, 3, 8, 1, 9, 2};
            
            int[] result1 = sorter.sort(input.clone());
            List<String> trace1 = sorter.getTrace();
            
            sorter.clearTrace();
            int[] result2 = sorter.sort(input.clone());
            List<String> trace2 = sorter.getTrace();
            
            assertArrayEquals(result1, result2);
            assertEquals(trace1.size(), trace2.size());
        }
    }
    
    @Nested
    @DisplayName("тесты граничных условий")
    class BoundaryTests {
        
        @Test
        @DisplayName("максимальный int")
        void testMaxValue() {
            int[] input = {Integer.MAX_VALUE, 0, Integer.MAX_VALUE - 1};
            int[] result = sorter.sort(input);
            assertArrayEquals(new int[]{0, Integer.MAX_VALUE - 1, Integer.MAX_VALUE}, result);
        }
        
        @Test
        @DisplayName("минимальный int")
        void testMinValue() {
            int[] input = {Integer.MIN_VALUE, 0, Integer.MIN_VALUE + 1};
            int[] result = sorter.sort(input);
            assertArrayEquals(new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE + 1, 0}, result);
        }
        
        @Test
        @DisplayName("смешанные int'ы")
        void testMixedExtremes() {
            int[] input = {Integer.MAX_VALUE, Integer.MIN_VALUE, 0};
            int[] result = sorter.sort(input);
            assertArrayEquals(new int[]{Integer.MIN_VALUE, 0, Integer.MAX_VALUE}, result);
        }
    }
}
