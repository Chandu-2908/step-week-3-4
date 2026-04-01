import java.util.*;

/**
 * Problem 2: Client Risk Score Ranking
 * Implements Bubble Sort and Insertion Sort for client risk score ranking
 */

class Client {
    String name;
    int riskScore;
    double accountBalance;

    public Client(String name, int riskScore, double accountBalance) {
        this.name = name;
        this.riskScore = riskScore;
        this.accountBalance = accountBalance;
    }

    @Override
    public String toString() {
        return name + ":" + riskScore + " (Balance: $" + accountBalance + ")";
    }
}

public class Problem2_ClientRiskScoreRanking {

    // Bubble Sort - ascending risk score
    public static int bubbleSortByRiskScore(Client[] clients) {
        int n = clients.length;
        int swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (clients[j].riskScore > clients[j + 1].riskScore) {
                    // Swap
                    Client temp = clients[j];
                    clients[j] = clients[j + 1];
                    clients[j + 1] = temp;
                    swaps++;
                }
            }
        }

        return swaps;
    }

    // Insertion Sort - descending risk score + ascending account balance
    public static void insertionSortByRiskDescAndBalance(Client[] clients) {
        int n = clients.length;
        
        for (int i = 1; i < n; i++) {
            Client key = clients[i];
            int j = i - 1;
            
            // Shift elements: higher risk first, then lower balance
            while (j >= 0 && compareClientsDesc(clients[j], key) < 0) {
                clients[j + 1] = clients[j];
                j--;
            }
            
            clients[j + 1] = key;
        }
    }

    // Compare clients: descending by risk score, ascending by balance
    private static int compareClientsDesc(Client c1, Client c2) {
        if (c1.riskScore != c2.riskScore) {
            return Integer.compare(c2.riskScore, c1.riskScore); // Descending
        }
        return Double.compare(c1.accountBalance, c2.accountBalance); // Ascending
    }

    // Identify top N highest risk clients post-sort
    public static List<Client> getTopRiskClients(Client[] clients, int topN) {
        List<Client> topClients = new ArrayList<>();
        
        // First sort by risk descending
        Client[] sorted = clients.clone();
        insertionSortByRiskDescAndBalance(sorted);
        
        for (int i = 0; i < Math.min(topN, sorted.length); i++) {
            topClients.add(sorted[i]);
        }
        
        return topClients;
    }

    public static void main(String[] args) {
        System.out.println("=== PROBLEM 2: Client Risk Score Ranking ===\n");

        // Test Case 1: Bubble Sort (ascending)
        System.out.println("Test Case 1: Bubble Sort (Ascending Risk)");
        Client[] clients1 = {
            new Client("clientC", 80, 50000),
            new Client("clientA", 20, 100000),
            new Client("clientB", 50, 75000)
        };

        System.out.println("Input:");
        for (Client c : clients1) {
            System.out.println("  " + c);
        }

        int swaps = bubbleSortByRiskScore(clients1);
        System.out.println("\nBubbleSort Result (ascending risk):");
        for (Client c : clients1) {
            System.out.println("  " + c);
        }
        System.out.println("Total Swaps: " + swaps);

        // Test Case 2: Insertion Sort (descending risk + ascending balance)
        System.out.println("\n\nTest Case 2: Insertion Sort (Desc Risk + Asc Balance)");
        Client[] clients2 = {
            new Client("clientC", 80, 50000),
            new Client("clientA", 20, 100000),
            new Client("clientB", 50, 75000),
            new Client("clientD", 80, 30000)  // Same risk as C, lower balance
        };

        System.out.println("Input:");
        for (Client c : clients2) {
            System.out.println("  " + c);
        }

        insertionSortByRiskDescAndBalance(clients2);
        System.out.println("\nInsertionSort Result (desc risk + asc balance):");
        for (Client c : clients2) {
            System.out.println("  " + c);
        }

        // Test Case 3: Top N highest risk clients
        System.out.println("\n\nTest Case 3: Top 3 Highest Risk Clients");
        Client[] clients3 = {
            new Client("clientC", 80, 50000),
            new Client("clientA", 20, 100000),
            new Client("clientB", 50, 75000),
            new Client("clientE", 95, 20000)
        };

        List<Client> topRisks = getTopRiskClients(clients3, 3);
        System.out.println("Top 3 risks:");
        for (Client c : topRisks) {
            System.out.println("  " + c);
        }
    }
}
