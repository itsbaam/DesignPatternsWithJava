package strategy;

import java.util.List;


/**
 * Strategy interface for implementing different sorting algorithms.
 * This interface defines the contract that all sorting strategies must follow.
 * Each concrete strategy will implement its own sorting algorithm while
 * maintaining the same method signature.
 */
public interface SortingStrategy {
  /**
  * Sorts a list of integers using the implemented sorting algorithm.
  * 
  * @param unsortedList The list of integers to be sorted
  * @return A sorted list of integers
  */
  List<Integer> sort(List<Integer> unsortedList);
}