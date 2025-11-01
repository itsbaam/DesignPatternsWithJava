package context;

import strategy.SortingStrategy;
import java.util.List;
import java.util.ArrayList;

public class SortingContext {
  private SortingStrategy strategy;
  private List<Integer> unsorted;
  private List<Integer> sorted;

  public SortingContext(List<Integer> listToSort) {
    this.unsorted = new ArrayList<>(listToSort);
    this.sorted = new ArrayList<>(listToSort.size());
  }

  public SortingContext(List<Integer> listToSort, SortingStrategy initialStrategy) {
    this(listToSort);  // call first constructor
    this.strategy = initialStrategy;
  }
  
  public void setSortingStrategy(SortingStrategy strategy) {
    this.strategy = strategy;
  }

  public void executeSort() {
    if (strategy == null) {
      throw new IllegalStateException("Sorting strategy not set");
    }
    this.sorted = strategy.sort(new ArrayList<>(unsorted));
  }

  public List<Integer> getUnsorted() {
    return new ArrayList<>(unsorted);
  }

  public List<Integer> getSorted() {
    return new ArrayList<>(sorted);
  }
  
  // public List<Integer> getSteps() {
  //  return steps
  // }

}