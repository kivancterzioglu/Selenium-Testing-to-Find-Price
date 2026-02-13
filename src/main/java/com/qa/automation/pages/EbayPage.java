package com.qa.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.qa.automation.utils.WaitUtils;

/**
 * Page Object Model for eBay e-commerce site
 */
public class EbayPage {
    
    private WebDriver driver;
    private WaitUtils waitUtils;
    
    @FindBy(id = "gh-ac")
    private WebElement searchBox;
    
    @FindBy(id = "gh-btn")
    private WebElement searchButton;
    
    public EbayPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils();
        PageFactory.initElements(driver, this);
    }
    
    public void navigateToHomePage() {
        driver.get("https://www.ebay.com");
    }
    
    public void searchProduct(String productName) {
        waitUtils.waitForElementVisible(driver, By.id("gh-ac"));
        searchBox.clear();
        searchBox.sendKeys(productName);
        searchButton.click();
    }
    
    public String getFirstProductPrice() {
        try {
            // Wait for search results
            waitUtils.waitForElementVisible(driver, By.cssSelector(".s-item"), 10);
            
            // Try to get price from first result
            WebElement priceElement = null;
            
            try {
                priceElement = waitUtils.waitForElementVisible(driver, 
                    By.cssSelector(".s-item__price"), 5);
            } catch (Exception e) {
                priceElement = waitUtils.waitForElementVisible(driver, 
                    By.cssSelector(".s-item__detail--primary"), 5);
            }
            
            if (priceElement != null) {
                return priceElement.getText();
            }
        } catch (Exception e) {
            System.err.println("Error extracting price from eBay: " + e.getMessage());
        }
        return "0";
    }
}

