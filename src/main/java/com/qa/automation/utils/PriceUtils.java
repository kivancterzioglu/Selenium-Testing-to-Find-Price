package com.qa.automation.utils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Utility class for price calculations
 */
public class PriceUtils {
    
    /**
     * Extracts numeric price from string
     * @param priceText Price text containing currency symbols and numbers
     * @return Double value of the price
     */
    public static double extractPrice(String priceText) {
        if (priceText == null || priceText.isEmpty()) {
            return 0.0;
        }
        
        // Remove all non-numeric characters except decimal point
        String cleaned = priceText.replaceAll("[^0-9.]", "");
        
        try {
            return Double.parseDouble(cleaned);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
    
    /**
     * Finds the cheapest price from a list
     * @param prices List of prices
     * @return Cheapest price
     */
    public static double findCheapest(List<Double> prices) {
        return prices.stream()
                .mapToDouble(Double::doubleValue)
                .min()
                .orElse(0.0);
    }
    
    /**
     * Finds the most expensive price from a list
     * @param prices List of prices
     * @return Most expensive price
     */
    public static double findMostExpensive(List<Double> prices) {
        return prices.stream()
                .mapToDouble(Double::doubleValue)
                .max()
                .orElse(0.0);
    }
    
    /**
     * Calculates average price
     * @param prices List of prices
     * @return Average price
     */
    public static double calculateAverage(List<Double> prices) {
        if (prices == null || prices.isEmpty()) {
            return 0.0;
        }
        
        return prices.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);
    }
}

