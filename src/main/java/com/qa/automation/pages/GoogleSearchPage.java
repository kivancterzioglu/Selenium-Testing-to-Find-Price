package com.qa.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.qa.automation.utils.WaitUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * Page Object Model for Google Search
 */
public class GoogleSearchPage {
    
    private WebDriver driver;
    private WaitUtils waitUtils;
    
    @FindBy(name = "q")
    private WebElement searchBox;
    
    @FindBy(name = "btnK")
    private WebElement searchButton;
    
    private By searchResults = By.cssSelector("div.g:not([data-ved]):not(.g-blk) a[href^='http']");
    private By adResults = By.cssSelector("div[data-text-ad]");
    
    public GoogleSearchPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils();
        PageFactory.initElements(driver, this);
    }
    
    public void navigateToGoogle() {
        driver.get("https://www.google.com");
        // Handle cookie consent if present
        try {
            waitUtils.waitForElementClickable(driver, By.id("L2AGLb"), 3);
            driver.findElement(By.id("L2AGLb")).click();
        } catch (Exception e) {
            // Cookie consent not present, continue
        }
    }
    
    public void search(String keyword) {
        waitUtils.waitForElementVisible(driver, By.name("q"));
        searchBox.clear();
        searchBox.sendKeys(keyword);
        
        try {
            waitUtils.waitForElementClickable(driver, By.name("btnK"));
            searchButton.click();
        } catch (Exception e) {
            // If button not clickable, press Enter
            searchBox.submit();
        }
        
        // Wait for search results
        waitUtils.waitForElementVisible(driver, By.cssSelector("div.g"), 10);
    }
    
    /**
     * Collects first N non-ad URLs from search results
     * @param count Number of URLs to collect
     * @return List of URLs
     */
    public List<String> getNonAdUrls(int count) {
        List<String> urls = new ArrayList<>();
        
        try {
            // Wait for search results to load
            waitUtils.waitForElementVisible(driver, By.cssSelector("div.g"), 10);
            
            // Get all search result links
            List<WebElement> resultLinks = driver.findElements(searchResults);
            
            for (WebElement link : resultLinks) {
                if (urls.size() >= count) {
                    break;
                }
                
                try {
                    String href = link.getAttribute("href");
                    if (href != null && !href.isEmpty() && 
                        !href.contains("google.com") && 
                        !href.contains("youtube.com/watch") &&
                        href.startsWith("http")) {
                        urls.add(href);
                    }
                } catch (Exception e) {
                    // Skip this link
                }
            }
        } catch (Exception e) {
            System.err.println("Error collecting URLs: " + e.getMessage());
        }
        
        return urls;
    }
}

