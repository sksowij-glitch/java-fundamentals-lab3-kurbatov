package lab05;

import java.util.Random;

public class Main {

    public static void main(String[] args) {

        int size = 10;
        long[] originalArray = generateRandomArray(size);

        System.out.print("Початковий масив: ");
        printArray(originalArray);

        long[] array1 = copyArray(originalArray);
        selectionSort(array1);

        System.out.print("Сортування вибором: ");
        printArray(array1);

        long[] array2 = copyArray(originalArray);
        insertionSort(array2);

        System.out.print("Сортування вставкою: ");
        printArray(array2);
    }

    // Створення масиву випадкових чисел
    public static long[] generateRandomArray(int size) {
        Random random = new Random();
        long[] array = new long[size];

        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(100);
        }

        return array;
    }

    // Сортування вибором за спаданням
    public static void selectionSort(long[] array) {

        for (int i = 0; i < array.length - 1; i++) {

            int maxIndex = i;

            for (int j = i + 1; j < array.length; j++) {
                if (array[j] > array[maxIndex]) {
                    maxIndex = j;
                }
            }

            long temp = array[i];
            array[i] = array[maxIndex];
            array[maxIndex] = temp;
        }
    }

    // Сортування вставкою за спаданням
    public static void insertionSort(long[] array) {

        for (int i = 1; i < array.length; i++) {

            long key = array[i];
            int j = i - 1;

            while (j >= 0 && array[j] < key) {
                array[j + 1] = array[j];
                j--;
            }

            array[j + 1] = key;
        }
    }

    // Копіювання масиву
    public static long[] copyArray(long[] original) {
        long[] copy = new long[original.length];

        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i];
        }

        return copy;
    }

    // Виведення масиву
    public static void printArray(long[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }
}
