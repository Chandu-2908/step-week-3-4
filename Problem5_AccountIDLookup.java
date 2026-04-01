import java.util.*;

/**
 * Problem 5: Account ID Lookup in Transaction Logs
 * Implements Linear Search and Binary Search for account ID lookups
 */

class AccountTransaction {
    String accountId;
    String transactionId;
    double amount;

    public AccountTransaction(String accountId, String transactionId, double amount) {
        this.accountId = accountId;
        this.transactionId = transactionId;
        this.amount = amount;
    }

    @Override
    public String toString() {
        return accountId + " (" + transactionId + ", $" + amount + ")";
    }
}

public class Problem5_AccountIDLookup {

    // ===== LINEAR SEARCH O(n) =====
    public static SearchResult linearSearchFirst(AccountTransaction[] logs, String accountId) {
        int comparisons = 0;
        
        for (int i = 0; i < logs.length; i++) {
            comparisons++;
            if (logs[i].accountId.equals(accountId)) {
                return new SearchResult(i, comparisons, true);
            }
        }
        
        return new SearchResult(-1, comparisons, false);
    }

    public static SearchResult linearSearchLast(AccountTransaction[] logs, String accountId) {
        int lastIndex = -1;
        int comparisons = 0;
        
        for (int i = 0; i < logs.length; i++) {
            comparisons++;
            if (logs[i].accountId.equals(accountId)) {
                lastIndex = i;
            }
        }
        
        return new SearchResult(lastIndex, comparisons, lastIndex != -1);
    }

    // Count occurrences using linear search
    public static int countOccurrencesLinear(AccountTransaction[] logs, String accountId) {
        int count = 0;
        
        for (AccountTransaction log : logs) {
            if (log.accountId.equals(accountId)) {
                count++;
            }
        }
        
        return count;
    }

    // ===== BINARY SEARCH O(log n) =====
    // Note: Array must be sorted by accountId
    public static SearchResult binarySearchExact(AccountTransaction[] logs, String accountId) {
        int comparisons = 0;
        int low = 0, high = logs.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            comparisons++;

            int cmp = accountId.compareTo(logs[mid].accountId);
            
            if (cmp == 0) {
                return new SearchResult(mid, comparisons, true);
            } else if (cmp < 0) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return new SearchResult(-1, comparisons, false);
    }

    // Binary search: find first occurrence
    public static int binarySearchFirst(AccountTransaction[] logs, String accountId) {
        int low = 0, high = logs.length - 1;
        int result = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (logs[mid].accountId.equals(accountId)) {
                result = mid;
                high = mid - 1;  // Continue searching left
            } else if (accountId.compareTo(logs[mid].accountId) < 0) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return result;
    }

    // Binary search: find last occurrence
    public static int binarySearchLast(AccountTransaction[] logs, String accountId) {
        int low = 0, high = logs.length - 1;
        int result = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (logs[mid].accountId.equals(accountId)) {
                result = mid;
                low = mid + 1;  // Continue searching right
            } else if (accountId.compareTo(logs[mid].accountId) < 0) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return result;
    }

    // Count occurrences using binary search
    public static int countOccurrencesBinary(AccountTransaction[] logs, String accountId) {
        int first = binarySearchFirst(logs, accountId);
        if (first == -1) return 0;
        
        int last = binarySearchLast(logs, accountId);
        return last - first + 1;
    }

    // Result class to track comparisons
    static class SearchResult {
        int index;
        int comparisons;
        boolean found;

        SearchResult(int index, int comparisons, boolean found) {
            this.index = index;
            this.comparisons = comparisons;
            this.found = found;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== PROBLEM 5: Account ID Lookup in Transaction Logs ===\n");

        // Unsorted logs for linear search
        System.out.println("Test Case 1: Linear Search (Unsorted)");
        AccountTransaction[] logsUnsorted = {
            new AccountTransaction("accD", "txn1", 100),
            new AccountTransaction("accB", "txn2", 200),
            new AccountTransaction("accA", "txn3", 150),
            new AccountTransaction("accB", "txn4", 300)
        };

        System.out.println("Logs:");
        for (AccountTransaction t : logsUnsorted) {
            System.out.println("  " + t);
        }

        SearchResult linearFirst = linearSearchFirst(logsUnsorted, "accB");
        System.out.println("\nLinear Search - First 'accB':");
        System.out.println("  Index: " + (linearFirst.found ? linearFirst.index : "not found") + 
                          ", Comparisons: " + linearFirst.comparisons);

        int countLinear = countOccurrencesLinear(logsUnsorted, "accB");
        System.out.println("Linear Search - Count 'accB': " + countLinear);

        // Sorted logs for binary search
        System.out.println("\n\nTest Case 2: Binary Search (Sorted)");
        AccountTransaction[] logsSorted = {
            new AccountTransaction("accA", "txn3", 150),
            new AccountTransaction("accB", "txn2", 200),
            new AccountTransaction("accB", "txn4", 300),
            new AccountTransaction("accC", "txn5", 250)
        };

        System.out.println("Sorted Logs:");
        for (AccountTransaction t : logsSorted) {
            System.out.println("  " + t);
        }

        SearchResult binaryExact = binarySearchExact(logsSorted, "accB");
        System.out.println("\nBinary Search - Exact Match 'accB':");
        System.out.println("  Index: " + (binaryExact.found ? binaryExact.index : "not found") + 
                          ", Comparisons: " + binaryExact.comparisons);

        int countBinary = countOccurrencesBinary(logsSorted, "accB");
        System.out.println("Binary Search - Count 'accB': " + countBinary);

        // Comparison: Linear vs Binary
        System.out.println("\n\nTest Case 3: Linear vs Binary Search Comparison");
        System.out.println("Target: 'accB'");
        System.out.println("Linear Search - Comparisons: " + linearFirst.comparisons + 
                          " (searches all elements in worst case)");
        System.out.println("Binary Search - Comparisons: " + binaryExact.comparisons + 
                          " (divides search space by half)");

        // Time complexity explanation
        System.out.println("\n=== TIME COMPLEXITY ANALYSIS ===");
        System.out.println("Linear Search: O(n) - must check each element");
        System.out.println("Binary Search: O(log n) - requires sorted input");
        System.out.println("For n=1,000,000:");
        System.out.println("  Linear: ~1,000,000 comparisons (worst case)");
        System.out.println("  Binary: ~20 comparisons (worst case)");
    }
}
