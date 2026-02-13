package com.qa.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.qa.automation.utils.WaitUtils;

/**
 * Page Object Model for Login Page
 */
public class LoginPage {
    
    private WebDriver driver;
    private WaitUtils waitUtils;
    
    @FindBy(id = "username")
    private WebElement usernameField;
    
    @FindBy(id = "password")
    private WebElement passwordField;
    
    @FindBy(css = "button[type='submit']")
    private WebElement loginButton;
    
    @FindBy(id = "message")
    private WebElement messageDiv;
    
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils();
        PageFactory.initElements(driver, this);
    }
    
    public void navigateToLoginPage() {
        String filePath = System.getProperty("user.dir") + "/src/main/resources/login.html";
        driver.get("file:///" + filePath.replace("\\", "/"));
        waitUtils.waitForElementVisible(driver, By.id("username"));
    }
    
    public void enterUsername(String username) {
        waitUtils.waitForElementVisible(driver, By.id("username"));
        usernameField.clear();
        usernameField.sendKeys(username);
    }
    
    public void enterPassword(String password) {
        waitUtils.waitForElementVisible(driver, By.id("password"));
        passwordField.clear();
        passwordField.sendKeys(password);
    }
    
    public void clickLoginButton() {
        waitUtils.waitForElementClickable(driver, By.cssSelector("button[type='submit']"));
        loginButton.click();
    }
    
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }
    
    public String getMessage() {
        waitUtils.waitForElementVisible(driver, By.id("message"), 5);
        return messageDiv.getText();
    }
    
    public boolean isLoginSuccessful() {
        try {
            String message = getMessage();
            return message.contains("Login successful");
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isLoginFailed() {
        try {
            String message = getMessage();
            return message.contains("Invalid username or password");
        } catch (Exception e) {
            return false;
        }
    }
}

