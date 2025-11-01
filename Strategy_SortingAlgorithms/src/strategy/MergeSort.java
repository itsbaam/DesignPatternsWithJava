package strategy;

import java.util.List;
import java.util.ArrayList;

/**
 * Merge Sort implementation of the SortingStrategy interface.
 * This algorithm works by dividing the list into smaller sublists until each sublist
 * contains one element, then merging these sublists to produce new sorted sublists
 * until there is only one sublist remaining.
 * 
 * Time Complexity: O(n log n) in all cases
 * Space Complexity: O(n) as it requires additional space for merging
 */
public class MergeSort implements SortingStrategy {
    
    @Override
    public List<Integer> sort(List<Integer> unsortedList) {
        // Base case: list of size 1 or empty is already sorted
        if (unsortedList.size() <= 1) {
            return unsortedList;
        }

        // Find the middle point to divide the list into two halves
        int middle = unsortedList.size() / 2;

        // Create sublists for left and right halves
        List<Integer> left = new ArrayList<>(unsortedList.subList(0, middle));
        List<Integer> right = new ArrayList<>(unsortedList.subList(middle, unsortedList.size()));

        // Recursively sort both halves
        left = sort(left);
        right = sort(right);

        // Merge the sorted halves
        return merge(left, right);
    }

    /**
     * Merges two sorted lists into a single sorted list
     * @param left First sorted list
     * @param right Second sorted list
     * @return Merged sorted list
     */
    private List<Integer> merge(List<Integer> left, List<Integer> right) {
        List<Integer> result = new ArrayList<>();
        int leftIndex = 0;
        int rightIndex = 0;

        // Compare elements from both lists and add smaller one to result
        while (leftIndex < left.size() && rightIndex < right.size()) {
            if (left.get(leftIndex) <= right.get(rightIndex)) {
                result.add(left.get(leftIndex));
                leftIndex++;
            } else {
                result.add(right.get(rightIndex));
                rightIndex++;
            }
        }

        // Add remaining elements from left list, if any
        while (leftIndex < left.size()) {
            result.add(left.get(leftIndex));
            leftIndex++;
        }

        // Add remaining elements from right list, if any
        while (rightIndex < right.size()) {
            result.add(right.get(rightIndex));
            rightIndex++;
        }

        return result;
    }
}