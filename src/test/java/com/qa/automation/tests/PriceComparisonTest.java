package com.qa.automation.tests;

import com.qa.automation.factory.WebDriverFactory;
import com.qa.automation.pages.AmazonPage;
import com.qa.automation.pages.EbayPage;
import com.qa.automation.pages.WalmartPage;
import com.qa.automation.utils.PriceUtils;
import com.qa.automation.utils.ReportGenerator;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.*;

/**
 * Test class for price comparison across multiple e-commerce sites
 */
public class PriceComparisonTest {
    
    private WebDriver driver;
    private Map<String, Double> sitePrices;
    private static final String PRODUCT_NAME = "iPhone";
    
    @BeforeClass
    public void setUp() {
        driver = WebDriverFactory.getDriver("chrome");
        sitePrices = new LinkedHashMap<>();
    }
    
    @Test(priority = 1, description = "Search and extract price from Amazon")
    public void testAmazonPrice() {
        System.out.println("Searching for " + PRODUCT_NAME + " on Amazon...");
        AmazonPage amazonPage = new AmazonPage(driver);
        amazonPage.navigateToHomePage();
        amazonPage.searchProduct(PRODUCT_NAME);
        
        String priceText = amazonPage.getFirstProductPrice();
        double price = PriceUtils.extractPrice(priceText);
        sitePrices.put("Amazon", price);
        
        System.out.println("Amazon price: $" + price);
    }
    
    @Test(priority = 2, description = "Search and extract price from eBay")
    public void testEbayPrice() {
        System.out.println("Searching for " + PRODUCT_NAME + " on eBay...");
        EbayPage ebayPage = new EbayPage(driver);
        ebayPage.navigateToHomePage();
        ebayPage.searchProduct(PRODUCT_NAME);
        
        String priceText = ebayPage.getFirstProductPrice();
        double price = PriceUtils.extractPrice(priceText);
        sitePrices.put("eBay", price);
        
        System.out.println("eBay price: $" + price);
    }
    
    @Test(priority = 3, description = "Search and extract price from Walmart")
    public void testWalmartPrice() {
        System.out.println("Searching for " + PRODUCT_NAME + " on Walmart...");
        WalmartPage walmartPage = new WalmartPage(driver);
        walmartPage.navigateToHomePage();
        walmartPage.searchProduct(PRODUCT_NAME);
        
        String priceText = walmartPage.getFirstProductPrice();
        double price = PriceUtils.extractPrice(priceText);
        sitePrices.put("Walmart", price);
        
        System.out.println("Walmart price: $" + price);
    }
    
    @Test(priority = 4, description = "Calculate and print price statistics")
    public void testPriceStatistics() {
        List<Double> prices = new ArrayList<>(sitePrices.values());
        
        double cheapest = PriceUtils.findCheapest(prices);
        double mostExpensive = PriceUtils.findMostExpensive(prices);
        double average = PriceUtils.calculateAverage(prices);
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("PRICE COMPARISON RESULTS");
        System.out.println("=".repeat(60));
        System.out.println("Cheapest Price: $" + String.format("%.2f", cheapest));
        System.out.println("Most Expensive Price: $" + String.format("%.2f", mostExpensive));
        System.out.println("Average Price: $" + String.format("%.2f", average));
        System.out.println("=".repeat(60) + "\n");
    }
    
    @Test(priority = 5, description = "Generate price comparison report")
    public void testGenerateReport() {
        List<Double> prices = new ArrayList<>(sitePrices.values());
        double cheapest = PriceUtils.findCheapest(prices);
        double mostExpensive = PriceUtils.findMostExpensive(prices);
        double average = PriceUtils.calculateAverage(prices);
        
        String reportPath = ReportGenerator.generatePriceComparisonReport(
            sitePrices, cheapest, mostExpensive, average
        );
        
        System.out.println("Report generated at: " + reportPath);
    }
    
    @AfterClass
    public void tearDown() {
        if (driver != null) {
            WebDriverFactory.closeDriver();
        }
    }
}

