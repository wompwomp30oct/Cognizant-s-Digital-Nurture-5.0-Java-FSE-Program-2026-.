package com.cognizant.algorithms.forecasting;

import java.util.HashMap;
import java.util.Map;

public class FinancialForecast {

    public static double calculateFutureValueRecursive(double principal, double annualGrowthRate, int years) {
        if (years == 0) {
            return principal;
        }
        return calculateFutureValueRecursive(principal, annualGrowthRate, years - 1) * (1 + annualGrowthRate);
    }

    private static final Map<String, Double> memo = new HashMap<>();

    public static double calculateFutureValueMemoized(double principal, double annualGrowthRate, int years) {
        if (years == 0) {
            return principal;
        }
        String key = principal + "-" + annualGrowthRate + "-" + years;
        if (memo.containsKey(key)) {
            return memo.get(key);
        }
        double result = calculateFutureValueMemoized(principal, annualGrowthRate, years - 1) * (1 + annualGrowthRate);
        memo.put(key, result);
        return result;
    }

    public static void main(String[] args) {
        double principal = 10000;
        double growthRate = 0.08;
        int years = 10;

        double resultRecursive = calculateFutureValueRecursive(principal, growthRate, years);
        System.out.printf("Recursive (no memo): Future value after %d years = %.2f%n", years, resultRecursive);

        double resultMemoized = calculateFutureValueMemoized(principal, growthRate, years);
        System.out.printf("Recursive (memoized): Future value after %d years = %.2f%n", years, resultMemoized);
    }
}