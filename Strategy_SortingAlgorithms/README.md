# Strategy Pattern - Sorting Algorithms

A Java implementation demonstrating the Strategy Design Pattern through various sorting algorithms.

## What is the Strategy Pattern?

The Strategy Pattern defines a family of algorithms, encapsulates each one, and makes them interchangeable. Strategy lets the algorithm vary independently from clients that use it.

### Key Components

1. **Strategy Interface** (`SortingStrategy`) - Defines the common interface for all algorithms
2. **Concrete Strategies** (BubbleSort, QuickSort, MergeSort, etc.) - Implement different variations of the algorithm
3. **Context** (`SortingContext`) - Maintains a reference to a Strategy object and delegates the algorithm execution to it

## Project Structure

```
Strategy_SortingAlgorithms/
├── src/
│   ├── strategy/
│   │   ├── SortingStrategy.java      # Strategy interface
│   │   ├── BubbleSort.java           # O(n²) sorting
│   │   ├── QuickSort.java            # O(n log n) average
│   │   ├── MergeSort.java            # O(n log n) guaranteed
│   │   ├── SelectionSort.java        # O(n²) sorting
│   │   └── InsertionSort.java        # O(n²) sorting
│   ├── context/
│   │   └── SortingContext.java       # Context class
│   ├── util/
│   │   └── ArrayGenerator.java       # Test data generation
│   └── main/
│       └── SortingDemo.java          # Demo application
└── README.md
```

## Implemented Sorting Algorithms

### Bubble Sort
- **Time Complexity**: O(n²)
- **Space Complexity**: O(1)
- **Best for**: Small datasets, educational purposes
- **Description**: Repeatedly steps through the list, compares adjacent elements and swaps them if they're in the wrong order

### Quick Sort
- **Time Complexity**: O(n log n) average, O(n²) worst case
- **Space Complexity**: O(log n)
- **Best for**: Large datasets, general-purpose sorting
- **Description**: Divides array using a pivot, recursively sorts partitions

### Merge Sort
- **Time Complexity**: O(n log n) in all cases
- **Space Complexity**: O(n)
- **Best for**: Guaranteed performance, stable sorting needed
- **Description**: Divides array into halves, recursively sorts, then merges

### Selection Sort
- **Time Complexity**: O(n²)
- **Space Complexity**: O(1)
- **Best for**: Small datasets, minimal memory usage
- **Description**: Repeatedly selects the minimum element and places it at the beginning

### Insertion Sort
- **Time Complexity**: O(n²) average, O(n) best case
- **Space Complexity**: O(1)
- **Best for**: Nearly sorted data, small datasets
- **Description**: Builds sorted array one element at a time by inserting elements into their correct position

## How to Use

### Basic Usage

```java
import context.SortingContext;
import strategy.BubbleSort;
import java.util.Arrays;
import java.util.List;

// Create a list to sort
List<Integer> numbers = Arrays.asList(64, 34, 25, 12, 22, 11, 90);

// Create context with the list
SortingContext context = new SortingContext(numbers);

// Set a sorting strategy
context.setSortingStrategy(new BubbleSort());

// Execute the sort
context.executeSort();

// Get the sorted result
List<Integer> sorted = context.getSorted();
System.out.println("Sorted: " + sorted);
```

### Switching Strategies at Runtime

```java
SortingContext context = new SortingContext(numbers);

// Use Bubble Sort
context.setSortingStrategy(new BubbleSort());
context.executeSort();
System.out.println("Bubble Sort: " + context.getSorted());

// Switch to Quick Sort
context.setSortingStrategy(new QuickSort());
context.executeSort();
System.out.println("Quick Sort: " + context.getSorted());

// Switch to Merge Sort
context.setSortingStrategy(new MergeSort());
context.executeSort();
System.out.println("Merge Sort: " + context.getSorted());
```

### Using Array Generator

```java
import util.ArrayGenerator;

// Generate random array
List<Integer> random = ArrayGenerator.generateRandom(100, 0, 1000);

// Generate nearly sorted array
List<Integer> nearlySorted = ArrayGenerator.generateNearlySorted(100, 5);

// Generate reverse sorted array
List<Integer> reversed = ArrayGenerator.generateReverseSorted(100);

// Generate array with duplicates
List<Integer> withDuplicates = ArrayGenerator.generateWithDuplicates(100, 10);
```

## Running the Demo

```bash
# Compile
javac -d bin src/**/*.java

# Run
java -cp bin main.SortingDemo
```

The demo will:
1. Test different sorting algorithms with various list sizes
2. Compare performance metrics
3. Test with different types of data (random, nearly sorted, reversed, duplicates)

## Benefits of Using Strategy Pattern

1. **Open/Closed Principle**: Open for extension (add new sorting algorithms), closed for modification (existing code doesn't change)
2. **Runtime Flexibility**: Switch algorithms dynamically based on data characteristics
3. **Testability**: Easy to test each strategy independently
4. **Maintainability**: Each algorithm is isolated in its own class
5. **Single Responsibility**: Each strategy class has one reason to change

## When to Use Strategy Pattern

- When you have multiple algorithms for a specific task
- When you want to switch algorithms at runtime
- When algorithms have similar behaviors but different implementations
- When you want to avoid large conditional statements for algorithm selection

## Learning Outcomes

This project demonstrates:
- ✅ Strategy Design Pattern implementation
- ✅ Interface-based programming
- ✅ Runtime algorithm selection
- ✅ Performance comparison between algorithms
- ✅ Clean, maintainable code structure

## License

This is a learning project for understanding design patterns.
