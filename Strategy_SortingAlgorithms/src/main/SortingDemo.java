package main;

import context.SortingContext;
import strategy.*;
import util.ArrayGenerator;
import java.util.List;

public class SortingDemo {
    public static void main(String[] args) {
        // Test with different sizes and types of lists
        testWithSize(10, "Small List");
        testWithSize(1000, "Medium List");
        testWithSize(10000, "Large List");
        
        // Test with different types of lists
        testWithDifferentTypes(1000);
    }

    private static void testWithSize(int size, String description) {
        System.out.println("\n=== Testing with " + description + " ===");
        List<Integer> numbers = ArrayGenerator.generateRandom(size, 0, 1000);
        
        // Create context
        SortingContext context = new SortingContext(numbers);
        
        // Test each sorting strategy
        testStrategyWithTime(context, new BubbleSort(), "Bubble Sort");
        testStrategyWithTime(context, new QuickSort(), "Quick Sort");
        testStrategyWithTime(context, new MergeSort(), "Merge Sort");
    }

    private static void testWithDifferentTypes(int size) {
        System.out.println("\n=== Testing with Different Types of Lists ===");
        
        // Test with nearly sorted list
        List<Integer> nearlySorted = ArrayGenerator.generateNearlySorted(size, 10);
        System.out.println("\nTesting with Nearly Sorted List:");
        testAllStrategies(new SortingContext(nearlySorted));

        // Test with reverse sorted list
        List<Integer> reverseSorted = ArrayGenerator.generateReverseSorted(size);
        System.out.println("\nTesting with Reverse Sorted List:");
        testAllStrategies(new SortingContext(reverseSorted));

        // Test with duplicates
        List<Integer> withDuplicates = ArrayGenerator.generateWithDuplicates(size, 20);
        System.out.println("\nTesting with Many Duplicates:");
        testAllStrategies(new SortingContext(withDuplicates));
    }

    private static void testAllStrategies(SortingContext context) {
        testStrategyWithTime(context, new BubbleSort(), "Bubble Sort");
        testStrategyWithTime(context, new QuickSort(), "Quick Sort");
        testStrategyWithTime(context, new MergeSort(), "Merge Sort");
    }

    private static void testStrategyWithTime(SortingContext context, SortingStrategy strategy, String strategyName) {
        context.setSortingStrategy(strategy);
        
        long startTime = System.nanoTime();
        context.executeSort();
        long endTime = System.nanoTime();
        
        double timeInMs = (endTime - startTime) / 1_000_000.0;
        System.out.printf("%s completed in %.2f ms%n", strategyName, timeInMs);
    }
}