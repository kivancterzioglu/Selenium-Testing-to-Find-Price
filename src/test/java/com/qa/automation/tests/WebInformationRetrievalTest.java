package com.qa.automation.tests;

import com.qa.automation.factory.WebDriverFactory;
import com.qa.automation.pages.GoogleSearchPage;
import com.qa.automation.services.ChatGPTService;
import com.qa.automation.services.ContentParser;
import com.qa.automation.utils.ReportGenerator;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.*;

/**
 * Test class for automated web information retrieval
 * Takes a keyword, searches Google, collects URLs, parses content, and generates summaries
 */
public class WebInformationRetrievalTest {
    
    private WebDriver driver;
    private GoogleSearchPage googlePage;
    private ContentParser contentParser;
    private ChatGPTService chatGPTService;
    private String keyword;
    private static final int URL_COUNT = 5;
    
    @BeforeClass
    public void setUp() {
        driver = WebDriverFactory.getDriver("chrome");
        googlePage = new GoogleSearchPage(driver);
        contentParser = new ContentParser();
        chatGPTService = new ChatGPTService();
        
        // Get keyword from system property or use default
        keyword = System.getProperty("search.keyword", "artificial intelligence");
        System.out.println("Search keyword: " + keyword);
    }
    
    @Test(priority = 1, description = "Perform Google search and collect URLs")
    public void testGoogleSearchAndCollectUrls() {
        System.out.println("Performing Google search for: " + keyword);
        googlePage.navigateToGoogle();
        googlePage.search(keyword);
        
        List<String> urls = googlePage.getNonAdUrls(URL_COUNT);
        
        System.out.println("\nCollected " + urls.size() + " URLs:");
        for (int i = 0; i < urls.size(); i++) {
            System.out.println((i + 1) + ". " + urls.get(i));
        }
        
        // Store URLs in test context for later use
        // In a real scenario, you might use TestNG's ITestContext
        assert urls.size() > 0 : "No URLs collected from search";
    }
    
    @Test(priority = 2, description = "Fetch and parse content from URLs", dependsOnMethods = "testGoogleSearchAndCollectUrls")
    public void testFetchAndParseContent() {
        googlePage.navigateToGoogle();
        googlePage.search(keyword);
        List<String> urls = googlePage.getNonAdUrls(URL_COUNT);
        
        System.out.println("\nFetching and parsing content from URLs...");
        
        for (String url : urls) {
            System.out.println("Processing: " + url);
            List<String> paragraphs = contentParser.parseMeaningfulParagraphs(url);
            System.out.println("  - Found " + paragraphs.size() + " meaningful paragraphs");
        }
    }
    
    @Test(priority = 3, description = "Generate summaries using ChatGPT service", dependsOnMethods = "testFetchAndParseContent")
    public void testGenerateSummaries() {
        googlePage.navigateToGoogle();
        googlePage.search(keyword);
        List<String> urls = googlePage.getNonAdUrls(URL_COUNT);
        
        System.out.println("\nGenerating summaries...");
        List<Map<String, String>> urlSummaries = new ArrayList<>();
        
        for (String url : urls) {
            System.out.println("Summarizing: " + url);
            String content = contentParser.getCombinedContent(url);
            String summary = chatGPTService.summarizeContent(content);
            
            Map<String, String> entry = new HashMap<>();
            entry.put("url", url);
            entry.put("summary", summary);
            urlSummaries.add(entry);
            
            System.out.println("Summary: " + summary.substring(0, Math.min(100, summary.length())) + "...");
        }
        
        // Store for report generation
        // In real scenario, use TestNG context or class variables
    }
    
    @Test(priority = 4, description = "Generate comparative conclusion and report", dependsOnMethods = "testGenerateSummaries")
    public void testGenerateReport() {
        googlePage.navigateToGoogle();
        googlePage.search(keyword);
        List<String> urls = googlePage.getNonAdUrls(URL_COUNT);
        
        List<Map<String, String>> urlSummaries = new ArrayList<>();
        List<String> summaries = new ArrayList<>();
        
        for (String url : urls) {
            String content = contentParser.getCombinedContent(url);
            String summary = chatGPTService.summarizeContent(content);
            
            Map<String, String> entry = new HashMap<>();
            entry.put("url", url);
            entry.put("summary", summary);
            urlSummaries.add(entry);
            summaries.add(summary);
        }
        
        // Generate comparative conclusion
        String conclusion = chatGPTService.generateComparativeConclusion(summaries);
        
        // Generate report
        String reportPath = ReportGenerator.generateWebInfoReport(keyword, urlSummaries, conclusion);
        
        System.out.println("\n" + "=".repeat(80));
        System.out.println("WEB INFORMATION RETRIEVAL COMPLETE");
        System.out.println("=".repeat(80));
        System.out.println("Keyword: " + keyword);
        System.out.println("URLs Processed: " + urls.size());
        System.out.println("Report Generated: " + reportPath);
        System.out.println("=".repeat(80));
    }
    
    @AfterClass
    public void tearDown() {
        if (driver != null) {
            WebDriverFactory.closeDriver();
        }
    }
}

