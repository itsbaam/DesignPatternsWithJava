package util;

import java.util.List;
import java.util.ArrayList;
import java.util.Random;
import java.util.Collections;

/**
 * Utility class to generate different types of arrays/lists for sorting demonstrations
 */
public class ArrayGenerator {
    private static final Random random = new Random();

    /**
     * Generates a list of random integers within a specified range
     * @param size The size of the list to generate
     * @param min Minimum value (inclusive)
     * @param max Maximum value (exclusive)
     * @return List of random integers
     */
    public static List<Integer> generateRandom(int size, int min, int max) {
        List<Integer> list = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            list.add(random.nextInt(max - min) + min);
        }
        return list;
    }

    /**
     * Generates a nearly sorted list (few elements out of place)
     * @param size The size of the list to generate
     * @param swaps Number of swaps to perform to make it nearly sorted
     * @return Nearly sorted list
     */
    public static List<Integer> generateNearlySorted(int size, int swaps) {
        List<Integer> list = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            list.add(i);
        }
        
        // Perform random swaps
        for (int i = 0; i < swaps; i++) {
            int pos1 = random.nextInt(size);
            int pos2 = random.nextInt(size);
            Collections.swap(list, pos1, pos2);
        }
        return list;
    }

    /**
     * Generates a reverse sorted list (worst case for many algorithms)
     * @param size The size of the list to generate
     * @return Reverse sorted list
     */
    public static List<Integer> generateReverseSorted(int size) {
        List<Integer> list = new ArrayList<>(size);
        for (int i = size - 1; i >= 0; i--) {
            list.add(i);
        }
        return list;
    }

    /**
     * Generates a list with many duplicate values
     * @param size The size of the list to generate
     * @param uniqueValues Number of unique values to use
     * @return List with duplicates
     */
    public static List<Integer> generateWithDuplicates(int size, int uniqueValues) {
        List<Integer> list = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            list.add(random.nextInt(uniqueValues));
        }
        return list;
    }
}