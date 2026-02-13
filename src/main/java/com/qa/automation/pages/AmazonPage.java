package com.qa.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.qa.automation.utils.WaitUtils;

/**
 * Page Object Model for Amazon e-commerce site
 */
public class AmazonPage {
    
    private WebDriver driver;
    private WaitUtils waitUtils;
    
    @FindBy(id = "twotabsearchtextbox")
    private WebElement searchBox;
    
    @FindBy(id = "nav-search-submit-button")
    private WebElement searchButton;
    
    private By firstProductPrice = By.cssSelector(".a-price-whole, .a-price .a-offscreen");
    
    public AmazonPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils();
        PageFactory.initElements(driver, this);
    }
    
    public void navigateToHomePage() {
        driver.get("https://www.amazon.com");
    }
    
    public void searchProduct(String productName) {
        waitUtils.waitForElementVisible(driver, By.id("twotabsearchtextbox"));
        searchBox.clear();
        searchBox.sendKeys(productName);
        searchButton.click();
    }
    
    public String getFirstProductPrice() {
        try {
            // Wait for search results
            waitUtils.waitForElementVisible(driver, By.cssSelector("[data-component-type='s-search-result']"), 10);
            
            // Try multiple selectors for price
            WebElement priceElement = null;
            
            try {
                priceElement = waitUtils.waitForElementVisible(driver, 
                    By.cssSelector(".a-price-whole"), 5);
            } catch (Exception e) {
                try {
                    priceElement = waitUtils.waitForElementVisible(driver, 
                        By.cssSelector(".a-price .a-offscreen"), 5);
                } catch (Exception e2) {
                    priceElement = waitUtils.waitForElementVisible(driver, 
                        By.cssSelector("[data-a-color='price'] .a-offscreen"), 5);
                }
            }
            
            if (priceElement != null) {
                String priceText = priceElement.getText();
                // If price is in offscreen element, get attribute
                if (priceText.isEmpty()) {
                    priceText = priceElement.getAttribute("textContent");
                }
                return priceText;
            }
        } catch (Exception e) {
            System.err.println("Error extracting price from Amazon: " + e.getMessage());
        }
        return "0";
    }
}

