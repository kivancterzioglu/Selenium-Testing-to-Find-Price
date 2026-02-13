package com.qa.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.qa.automation.utils.WaitUtils;

/**
 * Page Object Model for Walmart e-commerce site
 */
public class WalmartPage {
    
    private WebDriver driver;
    private WaitUtils waitUtils;
    
    @FindBy(name = "query")
    private WebElement searchBox;
    
    @FindBy(css = "button[type='submit']")
    private WebElement searchButton;
    
    public WalmartPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils();
        PageFactory.initElements(driver, this);
    }
    
    public void navigateToHomePage() {
        driver.get("https://www.walmart.com");
    }
    
    public void searchProduct(String productName) {
        waitUtils.waitForElementVisible(driver, By.name("query"));
        searchBox.clear();
        searchBox.sendKeys(productName);
        searchButton.click();
    }
    
    public String getFirstProductPrice() {
        try {
            // Wait for search results
            waitUtils.waitForElementVisible(driver, By.cssSelector("[data-testid='item-stack']"), 10);
            
            // Try to get price from first result
            WebElement priceElement = null;
            
            try {
                priceElement = waitUtils.waitForElementVisible(driver, 
                    By.cssSelector("[itemprop='price']"), 5);
            } catch (Exception e) {
                try {
                    priceElement = waitUtils.waitForElementVisible(driver, 
                        By.cssSelector(".price-current"), 5);
                } catch (Exception e2) {
                    priceElement = waitUtils.waitForElementVisible(driver, 
                        By.cssSelector("[data-automation-id='product-price']"), 5);
                }
            }
            
            if (priceElement != null) {
                return priceElement.getText();
            }
        } catch (Exception e) {
            System.err.println("Error extracting price from Walmart: " + e.getMessage());
        }
        return "0";
    }
}

