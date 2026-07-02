package com.cognizant.algorithms.search;

public class SearchAlgorithms {

    // Linear Search — O(n) worst/average case, O(1) best case
    // Works on ANY array, sorted or not.
    public static Product linearSearch(Product[] products, int targetId) {
        for (Product p : products) {
            if (p.getProductId() == targetId) {
                return p; // found — could be as fast as the first element (best case)
            }
        }
        return null; // not found — worst case, checked every element
    }

    // Binary Search — O(log n) worst/average case, O(1) best case
    // REQUIRES the array to be sorted by productId beforehand.
    public static Product binarySearch(Product[] sortedProducts, int targetId) {
        int low = 0;
        int high = sortedProducts.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2; // avoids integer overflow vs (low+high)/2
            int midId = sortedProducts[mid].getProductId();

            if (midId == targetId) {
                return sortedProducts[mid];
            } else if (midId < targetId) {
                low = mid + 1;  // discard left half
            } else {
                high = mid - 1; // discard right half
            }
        }
        return null; // not found
    }
}