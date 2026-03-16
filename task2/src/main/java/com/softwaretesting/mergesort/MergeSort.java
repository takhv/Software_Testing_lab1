package com.softwaretesting.mergesort;

import java.util.ArrayList;
import java.util.List;

/**
 * реализация алгоритма сортировки слиянием с отслеживанием характерных точек
 * 
 * CP1 - начало сортировки массива
 * CP2 - проверка на массив из 1 элемента
 * CP3 - разделение массива на две части
 * CP4 - рекурсивный вызов для левой половины
 * CP5 - рекурсивный вызов для правой половины
 * CP6 - начало слияния отсортированных частей
 * CP7 - сравнение элементов при слиянии
 * CP8 - копирование оставшихся элементов левой части
 * CP9 - копирование оставшихся элементов правой части
 * CP10 - конец сортировки
 */
public class MergeSort {
    
    private List<String> trace;
    private boolean trackingEnabled;
    
    public MergeSort() {
        this.trace = new ArrayList<>();
        this.trackingEnabled = false;
    }
    
    /**
     * Включить отслеживание характерных точек
     */
    public void enableTracking() {
        this.trackingEnabled = true;
        this.trace.clear();
    }
    
    /**
     * Отключить отслеживание характерных точек
     */
    public void disableTracking() {
        this.trackingEnabled = false;
    }
    
    /**
     * Получить последовательность попадания в характерные точки
     */
    public List<String> getTrace() {
        return new ArrayList<>(trace);
    }
    
    /**
     * Очистить трассировку
     */
    public void clearTrace() {
        this.trace.clear();
    }
    
    /**
     * Записать попадание в характерную точку
     */
    private void recordCheckpoint(String checkpoint) {
        if (trackingEnabled) {
            trace.add(checkpoint);
        }
    }
    
    /**
     * Основной метод сортировки (публичный интерфейс)
     * @param array массив для сортировки
     * @return отсортированный массив
     */
    public int[] sort(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("не может быть null");
        }
        
        recordCheckpoint("CP1");
        
        if (array.length == 0) {
            recordCheckpoint("CP10");
            return array;
        }
        
        int[] result = mergeSort(array, 0, array.length - 1);
        recordCheckpoint("CP10");
        return result;
    }
    
    /**
     * Рекурсивная функция сортировки слиянием
     * @param array исходный массив
     * @param left левая граница
     * @param right правая граница
     * @return отсортированный подмассив
     */
    private int[] mergeSort(int[] array, int left, int right) {
        // CP2: массив из одного элемента
        if (left == right) {
            recordCheckpoint("CP2");
            return new int[]{array[left]};
        }
        
        // CP3: разделение массива на две части
        int mid = left + (right - left) / 2;
        recordCheckpoint("CP3");
        
        // CP4: рекурсивный вызов для левой половины
        recordCheckpoint("CP4");
        int[] leftArray = mergeSort(array, left, mid);
        
        // CP5: рекурсивный вызов для правой половины
        recordCheckpoint("CP5");
        int[] rightArray = mergeSort(array, mid + 1, right);
        
        // CP6: начало слияния
        recordCheckpoint("CP6");
        return merge(leftArray, rightArray);
    }
    
    /**
     * Слияние двух отсортированных массивов
     * @param left левый отсортированный массив
     * @param right правый отсортированный массив
     * @return объединённый отсортированный массив
     */
    private int[] merge(int[] left, int[] right) {
        int[] result = new int[left.length + right.length];
        int i = 0, j = 0, k = 0;
        
        // слияние с сравнением элементов
        while (i < left.length && j < right.length) {
            // CP7: сравнение элементов
            recordCheckpoint("CP7");
            
            if (left[i] <= right[j]) {
                result[k++] = left[i++];
            } else {
                result[k++] = right[j++];
            }
        }
        
        // CP8: копирование оставшихся элементов левой части
        if (i < left.length) {
            recordCheckpoint("CP8");
            while (i < left.length) {
                result[k++] = left[i++];
            }
        }
        
        // CP9: копирование оставшихся элементов правой части
        if (j < right.length) {
            recordCheckpoint("CP9");
            while (j < right.length) {
                result[k++] = right[j++];
            }
        }
        
        return result;
    }
    
    /**
     * Проверка, что массив отсортирован
     */
    public static boolean isSorted(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            if (array[i] > array[i + 1]) {
                return false;
            }
        }
        return true;
    }
}
