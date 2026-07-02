package com.cognizant.algorithms.search;

import java.util.Arrays;
import java.util.Comparator;

public class SearchDemo {
    public static void main(String[] args) {
        // Unsorted array — used for linear search
        Product[] unsortedCatalog = {
            new Product(105, "Wireless Mouse", "Electronics"),
            new Product(101, "Yoga Mat", "Fitness"),
            new Product(110, "Bluetooth Speaker", "Electronics"),
            new Product(103, "Running Shoes", "Fitness"),
            new Product(108, "Desk Lamp", "Home")
        };

        // Sorted copy — required for binary search
        Product[] sortedCatalog = Arrays.copyOf(unsortedCatalog, unsortedCatalog.length);
        Arrays.sort(sortedCatalog, Comparator.comparingInt(Product::getProductId));

        int targetId = 103;

        Product linearResult = SearchAlgorithms.linearSearch(unsortedCatalog, targetId);
        System.out.println("Linear Search result: " + linearResult);

        Product binaryResult = SearchAlgorithms.binarySearch(sortedCatalog, targetId);
        System.out.println("Binary Search result: " + binaryResult);
    }
}