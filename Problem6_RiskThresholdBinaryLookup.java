import java.util.*;

/**
 * Problem 6: Risk Threshold Binary Lookup
 * Implements Linear Search and Binary Search variants (lower_bound, upper_bound)
 */

public class Problem6_RiskThresholdBinaryLookup {

    // ===== LINEAR SEARCH O(n) =====
    public static int linearSearchThreshold(int[] riskBands, int threshold) {
        int comparisons = 0;
        
        for (int i = 0; i < riskBands.length; i++) {
            comparisons++;
            if (riskBands[i] == threshold) {
                System.out.println("Comparisons: " + comparisons);
                return i;
            }
        }
        
        System.out.println("Comparisons: " + comparisons);
        return -1;
    }

    // ===== BINARY SEARCH VARIANTS =====

    // Lower Bound: find first element >= target
    // Returns index of first element >= target, or length if not found
    public static int lowerBound(int[] riskBands, int threshold) {
        int low = 0, high = riskBands.length;
        int comparisons = 0;

        while (low < high) {
            int mid = low + (high - low) / 2;
            comparisons++;

            if (riskBands[mid] < threshold) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        System.out.println("Comparisons: " + comparisons);
        return low;
    }

    // Upper Bound: find first element > target
    // Returns index of first element > target, or length if not found
    public static int upperBound(int[] riskBands, int threshold) {
        int low = 0, high = riskBands.length;
        int comparisons = 0;

        while (low < high) {
            int mid = low + (high - low) / 2;
            comparisons++;

            if (riskBands[mid] <= threshold) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        System.out.println("Comparisons: " + comparisons);
        return low;
    }

    // Floor: largest element <= target
    public static Integer floor(int[] riskBands, int threshold) {
        int low = 0, high = riskBands.length - 1;
        Integer result = null;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (riskBands[mid] <= threshold) {
                result = riskBands[mid];
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return result;
    }

    // Ceiling: smallest element >= target
    public static Integer ceiling(int[] riskBands, int threshold) {
        int low = 0, high = riskBands.length - 1;
        Integer result = null;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (riskBands[mid] >= threshold) {
                result = riskBands[mid];
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return result;
    }

    // Find insertion point for new client
    // Returns index where threshold should be inserted to maintain sorted order
    public static int findInsertionPoint(int[] riskBands, int threshold) {
        int low = 0, high = riskBands.length;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (riskBands[mid] < threshold) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }

    // Dynamic risk band assignment
    public static String assignRiskBand(int[] riskBands, int clientRiskScore) {
        Integer ceiling = ceiling(riskBands, clientRiskScore);
        Integer floor = floor(riskBands, clientRiskScore);

        if (ceiling != null) {
            return "Assigned to band: " + ceiling + 
                   (floor != null ? " (between " + floor + " and " + ceiling + ")" : "");
        } else if (floor != null) {
            return "Assigned above band: " + floor;
        } else {
            return "Assigned below all bands";
        }
    }

    public static void main(String[] args) {
        System.out.println("=== PROBLEM 6: Risk Threshold Binary Lookup ===\n");

        int[] riskBands = {10, 25, 50, 100};

        System.out.println("Sorted Risk Bands: " + Arrays.toString(riskBands));
        System.out.println();

        // Test Case 1: Linear Search
        System.out.println("Test Case 1: Linear Search (threshold=30)");
        System.out.print("Result: ");
        int linearResult = linearSearchThreshold(riskBands, 30);
        System.out.println("Found at index: " + (linearResult != -1 ? linearResult : "not found"));
        System.out.println();

        // Test Case 2: Lower Bound
        System.out.println("Test Case 2: Lower Bound (threshold=30)");
        System.out.println("Find first element >= 30");
        int lbIdx = lowerBound(riskBands, 30);
        System.out.println("Result: index=" + lbIdx + 
                          (lbIdx < riskBands.length ? ", value=" + riskBands[lbIdx] : ", beyond array"));
        System.out.println();

        // Test Case 3: Upper Bound
        System.out.println("Test Case 3: Upper Bound (threshold=30)");
        System.out.println("Find first element > 30");
        int ubIdx = upperBound(riskBands, 30);
        System.out.println("Result: index=" + ubIdx + 
                          (ubIdx < riskBands.length ? ", value=" + riskBands[ubIdx] : ", beyond array"));
        System.out.println();

        // Test Case 4: Floor and Ceiling
        System.out.println("Test Case 4: Floor & Ceiling (threshold=30)");
        Integer floorVal = floor(riskBands, 30);
        Integer ceilingVal = ceiling(riskBands, 30);
        System.out.println("Floor (largest <= 30): " + floorVal);
        System.out.println("Ceiling (smallest >= 30): " + ceilingVal);
        System.out.println();

        // Test Case 5: Find Insertion Point
        System.out.println("Test Case 5: Find Insertion Point (client risk score=30)");
        int insertionPoint = findInsertionPoint(riskBands, 30);
        System.out.println("Insert at index: " + insertionPoint);
        System.out.println("This maintains sorted order: " + 
                          (insertionPoint > 0 ? riskBands[insertionPoint - 1] : "start") + 
                          " < 30 < " + 
                          (insertionPoint < riskBands.length ? riskBands[insertionPoint] : "end"));
        System.out.println();

        // Test Case 6: Dynamic Risk Band Assignment
        System.out.println("Test Case 6: Dynamic Risk Band Assignment");
        int[] testScores = {5, 15, 30, 75, 110};
        for (int score : testScores) {
            System.out.println("Client risk score " + score + ": " + assignRiskBand(riskBands, score));
        }
        System.out.println();

        // Test Case 7: Multiple same values
        System.out.println("Test Case 7: Handling Duplicate Values");
        int[] riskBandsWithDuplicates = {10, 25, 25, 50, 100};
        System.out.println("Risk bands with duplicates: " + Arrays.toString(riskBandsWithDuplicates));
        int lbDup = lowerBound(riskBandsWithDuplicates, 25);
        int ubDup = upperBound(riskBandsWithDuplicates, 25);
        System.out.println("Lower bound for 25: index=" + lbDup + ", value=" + riskBandsWithDuplicates[lbDup]);
        System.out.println("Upper bound for 25: index=" + ubDup + ", value=" + 
                          (ubDup < riskBandsWithDuplicates.length ? riskBandsWithDuplicates[ubDup] : "beyond array"));
        System.out.println("Range of 25s: index [" + lbDup + ", " + (ubDup - 1) + "]");
        System.out.println();

        // Complexity Analysis
        System.out.println("=== TIME COMPLEXITY ANALYSIS ===");
        System.out.println("Linear Search: O(n)");
        System.out.println("  Example: 4 elements → 4 comparisons (worst case)");
        System.out.println("\nBinary Search (lower/upper bound): O(log n)");
        System.out.println("  Example: 4 elements → ~2 comparisons (worst case)");
        System.out.println("\nFor 1,000,000 elements:");
        System.out.println("  Linear: ~1,000,000 comparisons");
        System.out.println("  Binary: ~20 comparisons");
    }
}
