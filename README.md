# Step Program - Weeks 3 & 4: Sorting and Searching Algorithms

This repository contains comprehensive implementations of sorting and searching algorithms applied to real-world banking and financial scenarios.

## Problems Overview

### Problem 1: Transaction Fee Sorting for Audit Compliance
**Scenario:** Banking transactions require sorting by fee for compliance audits.
- **Algorithms:** Bubble Sort (≤100) & Insertion Sort (100-1000)
- **Key Features:** Stability, duplicate handling, high-fee outlier detection
- **File:** `Problem1_TransactionFeeSorting.java`
- **Time Complexity:** O(n²)

### Problem 2: Client Risk Score Ranking
**Scenario:** Risk management team needs quick sorting of client risk scores.
- **Algorithms:** Bubble Sort (ascending) & Insertion Sort (descending + balance)
- **Key Features:** In-place sorting, top-N extraction
- **File:** `Problem2_ClientRiskScoreRanking.java`
- **Time Complexity:** O(n²)

### Problem 3: Historical Trade Volume Analysis
**Scenario:** Analyze 1 million trades by volume for market reports.
- **Algorithms:** Merge Sort (stable, guaranteed O(n log n)) & Quick Sort (in-place)
- **Key Features:** Merge two sorted lists, total volume computation
- **File:** `Problem3_HistoricalTradeVolumeAnalysis.java`
- **Time Complexity:** O(n log n) average, O(n²) worst case (Quick Sort)

### Problem 4: Portfolio Return Sorting
**Scenario:** Sort 10,000 assets by returns for investment recommendations.
- **Algorithms:** Merge Sort & Quick Sort with pivot selection strategies
- **Key Features:** Median-of-three & random pivot selection, multi-key sorting
- **File:** `Problem4_PortfolioReturnSorting.java`
- **Time Complexity:** O(n log n)

### Problem 5: Account ID Lookup in Transaction Logs
**Scenario:** Search 1 million transaction logs for specific account IDs.
- **Algorithms:** Linear Search & Binary Search
- **Key Features:** First/last occurrence, duplicate counting, comparison tracking
- **File:** `Problem5_AccountIDLookup.java`
- **Time Complexity:** O(n) linear, O(log n) binary

### Problem 6: Risk Threshold Binary Lookup
**Scenario:** Binary search optimal risk bands for client assignment.
- **Algorithms:** Linear & Binary Search variants (lower_bound, upper_bound)
- **Key Features:** Floor/ceiling values, insertion point finding, dynamic assignment
- **File:** `Problem6_RiskThresholdBinaryLookup.java`
- **Time Complexity:** O(n) linear, O(log n) binary

## Concepts Covered

### Sorting
- **Bubble Sort:** Adjacent swaps, early termination optimization
- **Insertion Sort:** Building sorted subarray, shift operations
- **Merge Sort:** Divide-conquer paradigm, guaranteed stability
- **Quick Sort:** In-place partitioning, pivot selection strategies
- **Stability:** Maintaining order of equal elements
- **Adaptive Sorting:** Performance based on input characteristics

### Searching
- **Linear Search:** Sequential scan, first/last occurrence
- **Binary Search:** Divide-and-conquer search, requires sorted input
- **Binary Variants:** lower_bound, upper_bound, floor, ceiling
- **Search Analysis:** Comparison counting, time complexity verification

## Time Complexity Summary

| Algorithm | Best | Average | Worst | Space | Stable |
|-----------|------|---------|-------|-------|--------|
| Bubble Sort | O(n) | O(n²) | O(n²) | O(1) | Yes |
| Insertion Sort | O(n) | O(n²) | O(n²) | O(1) | Yes |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) | O(n) | Yes |
| Quick Sort | O(n log n) | O(n log n) | O(n²) | O(log n) | No |
| Linear Search | O(1) | O(n) | O(n) | O(1) | N/A |
| Binary Search | O(1) | O(log n) | O(log n) | O(1) | N/A |

## How to Run

### Compile
```bash
javac Problem1_TransactionFeeSorting.java
javac Problem2_ClientRiskScoreRanking.java
javac Problem3_HistoricalTradeVolumeAnalysis.java
javac Problem4_PortfolioReturnSorting.java
javac Problem5_AccountIDLookup.java
javac Problem6_RiskThresholdBinaryLookup.java
```

### Execute
```bash
java Problem1_TransactionFeeSorting
java Problem2_ClientRiskScoreRanking
java Problem3_HistoricalTradeVolumeAnalysis
java Problem4_PortfolioReturnSorting
java Problem5_AccountIDLookup
java Problem6_RiskThresholdBinaryLookup
```

## Use Cases in Financial Domain

- **Audit Compliance:** Transaction sorting for regulatory reviews
- **Risk Management:** Client ranking for priority handling
- **Market Analysis:** High-volume trade identification and trends
- **Portfolio Management:** Asset allocation based on returns
- **Fraud Detection:** Account pattern analysis
- **KYC Review:** Risk-based client classification

## Key Learnings

1. **When to use which algorithm:**
   - Small data (≤100): Simple sorts (Bubble, Insertion)
   - Large data: Advanced sorts (Merge, Quick)
   - Unsorted lookup: Linear Search
   - Sorted lookup: Binary Search

2. **Stability matters:** When equal elements must preserve original order

3. **Space-time tradeoff:** Merge Sort uses extra memory for guaranteed O(n log n)

4. **Pivot selection:** Random vs median-of-three affects Quick Sort performance

5. **Search optimization:** Binary search is dramatically faster for large sorted datasets

## Repository Structure

```
step-week-3-4/
├── README.md
├── Problem1_TransactionFeeSorting.java
├── Problem2_ClientRiskScoreRanking.java
├── Problem3_HistoricalTradeVolumeAnalysis.java
├── Problem4_PortfolioReturnSorting.java
├── Problem5_AccountIDLookup.java
└── Problem6_RiskThresholdBinaryLookup.java
```

## Resources

- Sorting algorithm visualizations
- Time complexity analysis tools
- Test cases with expected outputs included in each file

---

**Author:** STEP Program  
**Branch:** week3-4-combined  
**Last Updated:** April 2026
