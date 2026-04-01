import java.util.*;

/**
 * Problem 3: Historical Trade Volume Analysis
 * Implements Merge Sort and Quick Sort for trade volume sorting
 */

class Trade {
    String id;
    int volume;

    public Trade(String id, int volume) {
        this.id = id;
        this.volume = volume;
    }

    @Override
    public String toString() {
        return id + ":" + volume;
    }
}

public class Problem3_HistoricalTradeVolumeAnalysis {

    // ===== MERGE SORT (Stable, O(n log n)) =====
    public static void mergeSort(Trade[] trades) {
        if (trades.length == 0) return;
        mergeSortHelper(trades, 0, trades.length - 1, new Trade[trades.length]);
    }

    private static void mergeSortHelper(Trade[] trades, int left, int right, Trade[] temp) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            
            // Sort left half
            mergeSortHelper(trades, left, mid, temp);
            
            // Sort right half
            mergeSortHelper(trades, mid + 1, right, temp);
            
            // Merge
            merge(trades, left, mid, right, temp);
        }
    }

    private static void merge(Trade[] trades, int left, int mid, int right, Trade[] temp) {
        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {
            if (trades[i].volume <= trades[j].volume) {
                temp[k++] = trades[i++];
            } else {
                temp[k++] = trades[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = trades[i++];
        }

        while (j <= right) {
            temp[k++] = trades[j++];
        }

        for (i = left; i <= right; i++) {
            trades[i] = temp[i];
        }
    }

    // ===== QUICK SORT (In-place, avg O(n log n)) =====
    public static void quickSort(Trade[] trades, boolean descending) {
        if (trades.length == 0) return;
        quickSortHelper(trades, 0, trades.length - 1, descending);
    }

    private static void quickSortHelper(Trade[] trades, int low, int high, boolean descending) {
        if (low < high) {
            int pi = partition(trades, low, high, descending);
            quickSortHelper(trades, low, pi - 1, descending);
            quickSortHelper(trades, pi + 1, high, descending);
        }
    }

    private static int partition(Trade[] trades, int low, int high, boolean descending) {
        // Pivot selection: median-of-three
        int mid = low + (high - low) / 2;
        Trade pivot = medianOfThree(trades, low, mid, high);
        
        // Move pivot to end
        int pivotIdx = findIndex(trades, low, high, pivot);
        Trade temp = trades[pivotIdx];
        trades[pivotIdx] = trades[high];
        trades[high] = temp;

        int i = low - 1;
        for (int j = low; j < high; j++) {
            boolean condition = descending ? 
                trades[j].volume > trades[high].volume : 
                trades[j].volume < trades[high].volume;
            
            if (condition) {
                i++;
                temp = trades[i];
                trades[i] = trades[j];
                trades[j] = temp;
            }
        }

        temp = trades[i + 1];
        trades[i + 1] = trades[high];
        trades[high] = temp;

        return i + 1;
    }

    private static Trade medianOfThree(Trade[] trades, int low, int mid, int high) {
        if (trades[low].volume > trades[mid].volume) {
            if (trades[mid].volume > trades[high].volume) return trades[mid];
            else if (trades[low].volume > trades[high].volume) return trades[high];
            else return trades[low];
        } else {
            if (trades[low].volume > trades[high].volume) return trades[low];
            else if (trades[mid].volume > trades[high].volume) return trades[high];
            else return trades[mid];
        }
    }

    private static int findIndex(Trade[] trades, int low, int high, Trade pivot) {
        for (int i = low; i <= high; i++) {
            if (trades[i].id.equals(pivot.id) && trades[i].volume == pivot.volume) {
                return i;
            }
        }
        return high;
    }

    // Merge two sorted trade lists
    public static Trade[] mergeTwoSortedLists(Trade[] list1, Trade[] list2) {
        Trade[] merged = new Trade[list1.length + list2.length];
        int i = 0, j = 0, k = 0;

        while (i < list1.length && j < list2.length) {
            if (list1[i].volume <= list2[j].volume) {
                merged[k++] = list1[i++];
            } else {
                merged[k++] = list2[j++];
            }
        }

        while (i < list1.length) {
            merged[k++] = list1[i++];
        }

        while (j < list2.length) {
            merged[k++] = list2[j++];
        }

        return merged;
    }

    // Compute total volume
    public static int computeTotalVolume(Trade[] trades) {
        int total = 0;
        for (Trade t : trades) {
            total += t.volume;
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println("=== PROBLEM 3: Historical Trade Volume Analysis ===\n");

        // Test Case 1: Merge Sort (ascending - stable)
        System.out.println("Test Case 1: Merge Sort (Ascending Volume - Stable)");
        Trade[] trades1 = {
            new Trade("trade3", 500),
            new Trade("trade1", 100),
            new Trade("trade2", 300)
        };

        System.out.println("Input:");
        for (Trade t : trades1) {
            System.out.println("  " + t);
        }

        mergeSort(trades1);
        System.out.println("\nMergeSort Result (ascending):");
        for (Trade t : trades1) {
            System.out.println("  " + t);
        }
        System.out.println("Note: Stable sort maintains original order for equal elements");

        // Test Case 2: Quick Sort (descending)
        System.out.println("\n\nTest Case 2: Quick Sort (Descending Volume)");
        Trade[] trades2 = {
            new Trade("trade3", 500),
            new Trade("trade1", 100),
            new Trade("trade2", 300)
        };

        System.out.println("Input:");
        for (Trade t : trades2) {
            System.out.println("  " + t);
        }

        quickSort(trades2, true);
        System.out.println("\nQuickSort Result (descending):");
        for (Trade t : trades2) {
            System.out.println("  " + t);
        }
        System.out.println("Pivot: median-of-three");

        // Test Case 3: Merge two sorted lists
        System.out.println("\n\nTest Case 3: Merge Morning & Afternoon Sessions");
        Trade[] morningSession = {
            new Trade("morning1", 100),
            new Trade("morning2", 300)
        };
        Trade[] afternoonSession = {
            new Trade("afternoon1", 200),
            new Trade("afternoon2", 400)
        };

        System.out.println("Morning session:");
        for (Trade t : morningSession) {
            System.out.println("  " + t);
        }
        System.out.println("Afternoon session:");
        for (Trade t : afternoonSession) {
            System.out.println("  " + t);
        }

        Trade[] merged = mergeTwoSortedLists(morningSession, afternoonSession);
        System.out.println("\nMerged result:");
        for (Trade t : merged) {
            System.out.println("  " + t);
        }
        System.out.println("Total volume: " + computeTotalVolume(merged));
    }
}
