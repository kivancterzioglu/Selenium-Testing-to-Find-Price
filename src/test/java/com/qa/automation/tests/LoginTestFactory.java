package com.qa.automation.tests;

import com.qa.automation.factory.WebDriverFactory;
import com.qa.automation.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import org.testng.Assert;

/**
 * TestNG Factory class for running login tests with multiple credential combinations
 */
public class LoginTestFactory {
    
    private String username;
    private String password;
    private boolean expectedSuccess;
    private String browser;
    
    public LoginTestFactory(String username, String password, boolean expectedSuccess, String browser) {
        this.username = username;
        this.password = password;
        this.expectedSuccess = expectedSuccess;
        this.browser = browser;
    }
    
    @Factory
    public static Object[] createLoginTests() {
        return new Object[] {
            new LoginTestFactory("admin", "password123", true, "chrome"),
            new LoginTestFactory("admin", "wrongpass", false, "chrome"),
            new LoginTestFactory("wronguser", "password123", false, "chrome"),
            new LoginTestFactory("user1", "pass1", false, "chrome"),
            new LoginTestFactory("admin", "password123", true, "firefox"),
            new LoginTestFactory("admin", "wrongpass", false, "firefox"),
            new LoginTestFactory("wronguser", "password123", false, "firefox")
        };
    }
    
    @BeforeMethod
    public void setUp() {
        WebDriverFactory.getDriver(browser);
    }
    
    @Test
    public void testLogin() {
        WebDriver driver = WebDriverFactory.getCurrentDriver();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateToLoginPage();
        
        loginPage.login(username, password);
        
        if (expectedSuccess) {
            Assert.assertTrue(loginPage.isLoginSuccessful(), 
                String.format("Login should succeed for username: %s", username));
            Assert.assertEquals(loginPage.getMessage(), "Login successful!",
                "Success message should be displayed");
        } else {
            Assert.assertTrue(loginPage.isLoginFailed(), 
                String.format("Login should fail for username: %s, password: %s", username, password));
            Assert.assertEquals(loginPage.getMessage(), "Invalid username or password!",
                "Error message should be displayed");
        }
    }
    
    @AfterMethod
    public void tearDown() {
        WebDriverFactory.closeDriver();
    }
    
    @Override
    public String toString() {
        return String.format("LoginTest[username=%s, password=%s, expectedSuccess=%s, browser=%s]",
            username, password, expectedSuccess, browser);
    }
}

