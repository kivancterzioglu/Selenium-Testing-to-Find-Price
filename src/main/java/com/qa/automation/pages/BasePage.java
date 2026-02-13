package com.qa.automation.pages;

import com.qa.automation.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

/**
 * Base page class with common functionality
 * Provides common setup for all page objects
 */
public abstract class BasePage {
    
    protected WebDriver driver;
    protected WaitUtils waitUtils;
    
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils();
        PageFactory.initElements(driver, this);
    }
}

