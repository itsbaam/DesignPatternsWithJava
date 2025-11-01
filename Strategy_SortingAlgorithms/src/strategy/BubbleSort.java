package strategy;

import java.util.List;

/**
 * Bubble Sort implementation of the SortingStrategy interface.
 * This algorithm works by repeatedly stepping through the list, comparing
 * adjacent elements and swapping them if they are in the wrong order.
 * 
 * Time Complexity: O(n²) where n is the number of elements
 * Space Complexity: O(1) as it sorts in-place
 */
public class BubbleSort implements SortingStrategy {
  @Override
  public List<Integer> sort(List<Integer> unsortedList) {
    int n = unsortedList.size();

    // Iterate through the list, each time moving the largest unsorted element
    // to its correct position at the end
    for (int i = n - 1; i >= 0; i--) {
      
      boolean swapped = false;
      
      // Compare adjacent elements and swap if they are in wrong order
      for (int j = 0; j < i; j++) {
        if (unsortedList.get(j) > unsortedList.get(j+1)) {
          int temp = unsortedList.get(j);
          unsortedList.set(j, unsortedList.get(j+1));
          unsortedList.set(j+1, temp);
          swapped = true;
        }
      }

      // If no swapping occurred, array is already sorted
      if (!swapped) {
        break;
      }
    }

    return unsortedList;
  }

}