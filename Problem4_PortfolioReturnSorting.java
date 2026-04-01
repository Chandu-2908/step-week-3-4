import java.util.*;

/**
 * Problem 4: Portfolio Return Sorting
 * Implements Merge Sort and Quick Sort for asset return sorting
 */

class Asset {
    String symbol;
    double returnRate;  // percentage
    double volatility;

    public Asset(String symbol, double returnRate, double volatility) {
        this.symbol = symbol;
        this.returnRate = returnRate;
        this.volatility = volatility;
    }

    @Override
    public String toString() {
        return symbol + ":" + String.format("%.1f%%", returnRate) + 
               " (Volatility: " + String.format("%.1f%%", volatility) + ")";
    }
}

public class Problem4_PortfolioReturnSorting {

    // ===== MERGE SORT (Stable, O(n log n)) - Ascending Return =====
    public static void mergeSortByReturn(Asset[] assets) {
        if (assets.length == 0) return;
        mergeSortHelper(assets, 0, assets.length - 1, new Asset[assets.length]);
    }

    private static void mergeSortHelper(Asset[] assets, int left, int right, Asset[] temp) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            
            mergeSortHelper(assets, left, mid, temp);
            mergeSortHelper(assets, mid + 1, right, temp);
            
            mergeByReturn(assets, left, mid, right, temp);
        }
    }

    private static void mergeByReturn(Asset[] assets, int left, int mid, int right, Asset[] temp) {
        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {
            if (assets[i].returnRate <= assets[j].returnRate) {
                temp[k++] = assets[i++];
            } else {
                temp[k++] = assets[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = assets[i++];
        }

        while (j <= right) {
            temp[k++] = assets[j++];
        }

        for (i = left; i <= right; i++) {
            assets[i] = temp[i];
        }
    }

    // ===== QUICK SORT (In-place, avg O(n log n)) - Desc Return + Asc Volatility =====
    public static void quickSortByReturnAndVolatility(Asset[] assets) {
        if (assets.length == 0) return;
        quickSortHelper(assets, 0, assets.length - 1);
    }

    private static void quickSortHelper(Asset[] assets, int low, int high) {
        if (low < high) {
            int pi = partition(assets, low, high);
            quickSortHelper(assets, low, pi - 1);
            quickSortHelper(assets, pi + 1, high);
        }
    }

    private static int partition(Asset[] assets, int low, int high) {
        // Pivot selection: median-of-three by return rate
        Asset pivot = medianOfThree(assets, low, low + (high - low) / 2, high);
        
        // Move pivot to end
        int pivotIdx = findIndex(assets, low, high, pivot);
        Asset temp = assets[pivotIdx];
        assets[pivotIdx] = assets[high];
        assets[high] = temp;

        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (compareAssets(assets[j], assets[high]) < 0) {
                i++;
                temp = assets[i];
                assets[i] = assets[j];
                assets[j] = temp;
            }
        }

        temp = assets[i + 1];
        assets[i + 1] = assets[high];
        assets[high] = temp;

        return i + 1;
    }

    // Compare: desc return first, then asc volatility
    private static int compareAssets(Asset a1, Asset a2) {
        if (a1.returnRate != a2.returnRate) {
            return Double.compare(a2.returnRate, a1.returnRate); // Descending return
        }
        return Double.compare(a1.volatility, a2.volatility); // Ascending volatility
    }

    private static Asset medianOfThree(Asset[] assets, int low, int mid, int high) {
        if (assets[low].returnRate > assets[mid].returnRate) {
            if (assets[mid].returnRate > assets[high].returnRate) return assets[mid];
            else if (assets[low].returnRate > assets[high].returnRate) return assets[high];
            else return assets[low];
        } else {
            if (assets[low].returnRate > assets[high].returnRate) return assets[low];
            else if (assets[mid].returnRate > assets[high].returnRate) return assets[high];
            else return assets[mid];
        }
    }

    private static int findIndex(Asset[] assets, int low, int high, Asset pivot) {
        for (int i = low; i <= high; i++) {
            if (assets[i].symbol.equals(pivot.symbol) && assets[i].returnRate == pivot.returnRate) {
                return i;
            }
        }
        return high;
    }

    // Random pivot selection (alternative)
    public static void quickSortRandomPivot(Asset[] assets) {
        if (assets.length == 0) return;
        quickSortRandomHelper(assets, 0, assets.length - 1);
    }

    private static void quickSortRandomHelper(Asset[] assets, int low, int high) {
        if (low < high) {
            int pi = partitionRandom(assets, low, high);
            quickSortRandomHelper(assets, low, pi - 1);
            quickSortRandomHelper(assets, pi + 1, high);
        }
    }

    private static int partitionRandom(Asset[] assets, int low, int high) {
        Random rand = new Random();
        int randomIdx = low + rand.nextInt(high - low + 1);
        
        Asset temp = assets[randomIdx];
        assets[randomIdx] = assets[high];
        assets[high] = temp;

        return partitionHelper(assets, low, high);
    }

    private static int partitionHelper(Asset[] assets, int low, int high) {
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (compareAssets(assets[j], assets[high]) < 0) {
                i++;
                Asset temp = assets[i];
                assets[i] = assets[j];
                assets[j] = temp;
            }
        }

        Asset temp = assets[i + 1];
        assets[i + 1] = assets[high];
        assets[high] = temp;

        return i + 1;
    }

    public static void main(String[] args) {
        System.out.println("=== PROBLEM 4: Portfolio Return Sorting ===\n");

        // Test Case 1: Merge Sort (ascending return - stable)
        System.out.println("Test Case 1: Merge Sort (Ascending Return - Stable)");
        Asset[] assets1 = {
            new Asset("AAPL", 12.0, 15.5),
            new Asset("TSLA", 8.0, 32.1),
            new Asset("GOOG", 15.0, 18.2)
        };

        System.out.println("Input:");
        for (Asset a : assets1) {
            System.out.println("  " + a);
        }

        mergeSortByReturn(assets1);
        System.out.println("\nMergeSort Result (ascending return):");
        for (Asset a : assets1) {
            System.out.println("  " + a);
        }
        System.out.println("Note: Preserves original order for ties (stable)");

        // Test Case 2: Quick Sort (descending return + ascending volatility)
        System.out.println("\n\nTest Case 2: Quick Sort (Desc Return + Asc Volatility)");
        Asset[] assets2 = {
            new Asset("AAPL", 12.0, 15.5),
            new Asset("TSLA", 8.0, 32.1),
            new Asset("GOOG", 15.0, 18.2),
            new Asset("MSFT", 12.0, 12.1)  // Same return as AAPL, lower volatility
        };

        System.out.println("Input:");
        for (Asset a : assets2) {
            System.out.println("  " + a);
        }

        quickSortByReturnAndVolatility(assets2);
        System.out.println("\nQuickSort Result (desc return + asc volatility):");
        for (Asset a : assets2) {
            System.out.println("  " + a);
        }
        System.out.println("Pivot: median-of-three");

        // Test Case 3: Quick Sort with random pivot
        System.out.println("\n\nTest Case 3: Quick Sort with Random Pivot");
        Asset[] assets3 = {
            new Asset("AAPL", 12.0, 15.5),
            new Asset("TSLA", 8.0, 32.1),
            new Asset("GOOG", 15.0, 18.2)
        };

        System.out.println("Input:");
        for (Asset a : assets3) {
            System.out.println("  " + a);
        }

        quickSortRandomPivot(assets3);
        System.out.println("\nQuickSort Result (random pivot):");
        for (Asset a : assets3) {
            System.out.println("  " + a);
        }
    }
}
