package strategy;

import java.util.List;

/**
 * Selection Sort implementation of the SortingStrategy interface.
 * This algorithm divides the input list into a sorted and an unsorted region,
 * and repeatedly selects the smallest element from the unsorted region to add to the sorted region.
 * 
 * Time Complexity: O(n²) in all cases
 * Space Complexity: O(1) as it sorts in-place
 */
public class SelectionSort implements SortingStrategy {
    
    @Override
    public List<Integer> sort(List<Integer> unsortedList) {
        int n = unsortedList.size();
        
        for (int i = 0; i < n - 1; i++) {
            // Find the minimum element in unsorted array
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (unsortedList.get(j) < unsortedList.get(minIdx)) {
                    minIdx = j;
                }
            }

            // Swap the found minimum element with the first element
            int temp = unsortedList.get(minIdx);
            unsortedList.set(minIdx, unsortedList.get(i));
            unsortedList.set(i, temp);
        }
        
        return unsortedList;
    }
}