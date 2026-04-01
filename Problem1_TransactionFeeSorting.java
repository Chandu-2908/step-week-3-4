import java.util.*;

/**
 * Problem 1: Transaction Fee Sorting for Audit Compliance
 * Implements Bubble Sort and Insertion Sort for transaction fee sorting
 */

class Transaction {
    String id;
    double fee;
    String timestamp;

    public Transaction(String id, double fee, String timestamp) {
        this.id = id;
        this.fee = fee;
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return id + ":" + fee + "@" + timestamp;
    }
}

public class Problem1_TransactionFeeSorting {

    // Bubble Sort - for small batches (≤ 100)
    public static int[] bubbleSortByFee(ArrayList<Transaction> transactions) {
        int n = transactions.size();
        int passes = 0;
        int swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            passes++;
            boolean swapped = false;
            
            for (int j = 0; j < n - i - 1; j++) {
                if (transactions.get(j).fee > transactions.get(j + 1).fee) {
                    // Swap adjacent transactions
                    Collections.swap(transactions, j, j + 1);
                    swaps++;
                    swapped = true;
                }
            }
            
            // Early termination if already sorted
            if (!swapped) {
                break;
            }
        }

        return new int[]{passes, swaps};
    }

    // Insertion Sort - for medium batches (100-1000)
    // Sorts by fee + timestamp for stable sorting
    public static void insertionSortByFeeAndTimestamp(ArrayList<Transaction> transactions) {
        int n = transactions.size();
        
        for (int i = 1; i < n; i++) {
            Transaction key = transactions.get(i);
            int j = i - 1;
            
            // Shift elements greater than key
            while (j >= 0 && compareTransactions(transactions.get(j), key) > 0) {
                transactions.set(j + 1, transactions.get(j));
                j--;
            }
            
            transactions.set(j + 1, key);
        }
    }

    // Compare transactions by fee, then by timestamp
    private static int compareTransactions(Transaction t1, Transaction t2) {
        if (t1.fee != t2.fee) {
            return Double.compare(t1.fee, t2.fee);
        }
        return t1.timestamp.compareTo(t2.timestamp);
    }

    // Flag high-fee outliers (> $50)
    public static List<Transaction> flagHighFeeOutliers(ArrayList<Transaction> transactions) {
        List<Transaction> outliers = new ArrayList<>();
        
        for (Transaction t : transactions) {
            if (t.fee > 50.0) {
                outliers.add(t);
            }
        }
        
        return outliers;
    }

    public static void main(String[] args) {
        // Test Case 1: Small batch (Bubble Sort)
        System.out.println("=== PROBLEM 1: Transaction Fee Sorting ===\n");
        System.out.println("Test Case 1: Bubble Sort (Small Batch)");
        
        ArrayList<Transaction> transactions1 = new ArrayList<>();
        transactions1.add(new Transaction("id1", 10.5, "10:00"));
        transactions1.add(new Transaction("id2", 25.0, "09:30"));
        transactions1.add(new Transaction("id3", 5.0, "10:15"));
        
        System.out.println("Input transactions:");
        for (Transaction t : transactions1) {
            System.out.println("  " + t);
        }
        
        int[] stats = bubbleSortByFee(transactions1);
        System.out.println("\nBubbleSort Result (sorted by fee):");
        for (Transaction t : transactions1) {
            System.out.println("  " + t);
        }
        System.out.println("Passes: " + stats[0] + ", Swaps: " + stats[1]);
        
        // Test Case 2: Medium batch (Insertion Sort)
        System.out.println("\n\nTest Case 2: Insertion Sort (Medium Batch)");
        ArrayList<Transaction> transactions2 = new ArrayList<>();
        transactions2.add(new Transaction("id1", 10.5, "10:00"));
        transactions2.add(new Transaction("id2", 25.0, "09:30"));
        transactions2.add(new Transaction("id3", 5.0, "10:15"));
        transactions2.add(new Transaction("id4", 25.0, "11:00"));
        
        System.out.println("Input transactions:");
        for (Transaction t : transactions2) {
            System.out.println("  " + t);
        }
        
        insertionSortByFeeAndTimestamp(transactions2);
        System.out.println("\nInsertionSort Result (sorted by fee + timestamp):");
        for (Transaction t : transactions2) {
            System.out.println("  " + t);
        }
        
        // Test Case 3: Flag outliers
        System.out.println("\n\nTest Case 3: High-Fee Outliers (> $50)");
        ArrayList<Transaction> transactions3 = new ArrayList<>();
        transactions3.add(new Transaction("id1", 10.5, "10:00"));
        transactions3.add(new Transaction("id2", 75.0, "09:30"));
        transactions3.add(new Transaction("id3", 5.0, "10:15"));
        transactions3.add(new Transaction("id4", 55.5, "11:00"));
        
        List<Transaction> outliers = flagHighFeeOutliers(transactions3);
        System.out.println("High-fee outliers: " + (outliers.isEmpty() ? "none" : outliers));
    }
}
