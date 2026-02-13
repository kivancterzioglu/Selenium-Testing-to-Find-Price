package com.qa.automation.utils;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

/**
 * Utility class for generating text-based reports
 */
public class ReportGenerator {
    
    private static final String REPORT_DIR = "reports/";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
    
    /**
     * Generates a price comparison report
     * @param sitePrices Map of site names and their prices
     * @param cheapest Cheapest price
     * @param mostExpensive Most expensive price
     * @param average Average price
     * @return Path to the generated report
     */
    public static String generatePriceComparisonReport(Map<String, Double> sitePrices, 
                                                       double cheapest, 
                                                       double mostExpensive, 
                                                       double average) {
        // Ensure reports directory exists
        File reportDir = new File(REPORT_DIR);
        if (!reportDir.exists()) {
            reportDir.mkdirs();
        }
        
        String fileName = REPORT_DIR + "price_comparison_" + LocalDateTime.now().format(FORMATTER) + ".txt";
        
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("=".repeat(60) + "\n");
            writer.write("PRICE COMPARISON REPORT\n");
            writer.write("=".repeat(60) + "\n");
            writer.write("Generated: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) + "\n\n");
            
            writer.write("PRODUCT PRICES BY SITE:\n");
            writer.write("-".repeat(60) + "\n");
            for (Map.Entry<String, Double> entry : sitePrices.entrySet()) {
                writer.write(String.format("%-30s: $%.2f\n", entry.getKey(), entry.getValue()));
            }
            
            writer.write("\n");
            writer.write("STATISTICS:\n");
            writer.write("-".repeat(60) + "\n");
            writer.write(String.format("Cheapest Price    : $%.2f\n", cheapest));
            writer.write(String.format("Most Expensive    : $%.2f\n", mostExpensive));
            writer.write(String.format("Average Price     : $%.2f\n", average));
            
            writer.write("\n");
            writer.write("=".repeat(60) + "\n");
            
            System.out.println("Price comparison report generated: " + fileName);
            return fileName;
        } catch (IOException e) {
            System.err.println("Error generating price comparison report: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Generates a web information retrieval report
     * @param keyword Search keyword
     * @param urlSummaries List of URL and summary pairs
     * @param conclusion Final comparative conclusion
     * @return Path to the generated report
     */
    public static String generateWebInfoReport(String keyword, 
                                               List<Map<String, String>> urlSummaries, 
                                               String conclusion) {
        // Ensure reports directory exists
        File reportDir = new File(REPORT_DIR);
        if (!reportDir.exists()) {
            reportDir.mkdirs();
        }
        
        String fileName = REPORT_DIR + "web_info_" + LocalDateTime.now().format(FORMATTER) + ".txt";
        
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("=".repeat(80) + "\n");
            writer.write("WEB INFORMATION RETRIEVAL REPORT\n");
            writer.write("=".repeat(80) + "\n");
            writer.write("Generated: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) + "\n\n");
            
            writer.write("SEARCH KEYWORD: " + keyword + "\n\n");
            
            writer.write("WEBSITE SUMMARIES:\n");
            writer.write("-".repeat(80) + "\n");
            
            for (int i = 0; i < urlSummaries.size(); i++) {
                Map<String, String> entry = urlSummaries.get(i);
                writer.write(String.format("\n[%d] %s\n", i + 1, entry.get("url")));
                writer.write("Summary: " + entry.get("summary") + "\n");
                writer.write("-".repeat(80) + "\n");
            }
            
            writer.write("\n");
            writer.write("COMPARATIVE CONCLUSION:\n");
            writer.write("-".repeat(80) + "\n");
            writer.write(conclusion + "\n");
            
            writer.write("\n");
            writer.write("=".repeat(80) + "\n");
            
            System.out.println("Web information report generated: " + fileName);
            return fileName;
        } catch (IOException e) {
            System.err.println("Error generating web info report: " + e.getMessage());
            return null;
        }
    }
}

