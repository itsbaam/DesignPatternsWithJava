package strategy;

import java.util.List;

/**
 * Quick Sort implementation of the SortingStrategy interface.
 * This algorithm works by selecting a 'pivot' element and partitioning the other elements
 * into two sub-arrays according to whether they are less than or greater than the pivot.
 * The sub-arrays are then recursively sorted.
 * 
 * Time Complexity: 
 * - Average case: O(n log n)
 * - Worst case: O(n²) when the list is already sorted or reverse sorted
 * Space Complexity: O(log n) due to recursion stack
 */
public class QuickSort implements SortingStrategy {
    
    @Override
    public List<Integer> sort(List<Integer> unsortedList) {
        quickSort(unsortedList, 0, unsortedList.size() - 1);
        return unsortedList;
    }

    /**
     * Recursive helper method to perform quicksort on a portion of the list
     * @param list The list being sorted
     * @param low Starting index of the portion to sort
     * @param high Ending index of the portion to sort
     */
    private void quickSort(List<Integer> list, int low, int high) {
        if (low < high) {
            // Find the partition index
            int pi = partition(list, low, high);

            // Recursively sort elements before and after partition
            quickSort(list, low, pi - 1);
            quickSort(list, pi + 1, high);
        }
    }

    /**
     * Partitions the list around a pivot element
     * @param list The list to partition
     * @param low Starting index of the portion to partition
     * @param high Ending index of the portion to partition
     * @return The final position of the pivot element
     */
    private int partition(List<Integer> list, int low, int high) {
        // Choose the rightmost element as pivot
        int pivot = list.get(high);
        
        // Index of smaller element
        int i = (low - 1);

        // Compare each element with pivot
        for (int j = low; j < high; j++) {
            // If current element is smaller than pivot
            if (list.get(j) < pivot) {
                i++;    // increment index of smaller element
                
                int temp = list.get(i);
                list.set(i, list.get(j));
                list.set(j, temp);
            }
        }

        // Place pivot in its correct position
        int temp = list.get(i + 1);
        list.set(i + 1, list.get(high));
        list.set(high, temp);

        return i + 1;
    }
}