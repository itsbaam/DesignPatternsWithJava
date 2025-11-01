package strategy;

import java.util.List;

/**
 * Insertion Sort implementation of the SortingStrategy interface.
 * This algorithm builds the final sorted array one item at a time, by repeatedly
 * inserting a new element into the sorted portion of the array.
 * 
 * Time Complexity: 
 * - Best case: O(n) when array is already sorted
 * - Average/Worst case: O(n²)
 * Space Complexity: O(1) as it sorts in-place
 */
public class InsertionSort implements SortingStrategy {
    
    @Override
    public List<Integer> sort(List<Integer> unsortedList) {
        int n = unsortedList.size();
        
        for (int i = 1; i < n; i++) {
            int key = unsortedList.get(i);
            int j = i - 1;
            
            // Move elements that are greater than key
            // to one position ahead of their current position
            while (j >= 0 && unsortedList.get(j) > key) {
                unsortedList.set(j + 1, unsortedList.get(j));
                j = j - 1;
            }
            unsortedList.set(j + 1, key);
        }
        
        return unsortedList;
    }
}