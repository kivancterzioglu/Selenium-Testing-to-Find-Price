package com.qa.automation.tests;

import com.qa.automation.factory.WebDriverFactory;
import com.qa.automation.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.Assert;

/**
 * Test class for login functionality
 * Supports multiple browsers via TestNG parameters
 */
public class LoginTest {
    
    private WebDriver driver;
    private LoginPage loginPage;
    private String browser;
    
    @BeforeMethod
    @Parameters("browser")
    public void setUp(String browser) {
        this.browser = browser;
        driver = WebDriverFactory.getDriver(browser);
        loginPage = new LoginPage(driver);
        loginPage.navigateToLoginPage();
    }
    
    @Test(description = "Test successful login with correct credentials")
    public void testSuccessfulLogin() {
        loginPage.login("admin", "password123");
        
        Assert.assertTrue(loginPage.isLoginSuccessful(), 
            "Login should be successful with correct credentials");
        Assert.assertEquals(loginPage.getMessage(), "Login successful!",
            "Success message should be displayed");
    }
    
    @Test(description = "Test login failure with incorrect username")
    public void testLoginFailureWithIncorrectUsername() {
        loginPage.login("wronguser", "password123");
        
        Assert.assertTrue(loginPage.isLoginFailed(), 
            "Login should fail with incorrect username");
        Assert.assertEquals(loginPage.getMessage(), "Invalid username or password!",
            "Error message should be displayed");
    }
    
    @Test(description = "Test login failure with incorrect password")
    public void testLoginFailureWithIncorrectPassword() {
        loginPage.login("admin", "wrongpassword");
        
        Assert.assertTrue(loginPage.isLoginFailed(), 
            "Login should fail with incorrect password");
        Assert.assertEquals(loginPage.getMessage(), "Invalid username or password!",
            "Error message should be displayed");
    }
    
    @Test(description = "Test login failure with both incorrect credentials")
    public void testLoginFailureWithBothIncorrect() {
        loginPage.login("wronguser", "wrongpassword");
        
        Assert.assertTrue(loginPage.isLoginFailed(), 
            "Login should fail with both incorrect credentials");
        Assert.assertEquals(loginPage.getMessage(), "Invalid username or password!",
            "Error message should be displayed");
    }
    
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            WebDriverFactory.closeDriver();
        }
    }
}

