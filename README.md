# Selenium + TestNG Automation Project

A comprehensive QA Automation project implementing Selenium WebDriver with TestNG framework, following clean code principles and Page Object Model pattern.

## Project Structure

```
selenium-testng-project/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/qa/automation/
│   │   │       ├── factory/
│   │   │       │   └── WebDriverFactory.java      # WebDriver factory with ThreadLocal
│   │   │       ├── pages/
│   │   │       │   ├── BasePage.java              # Base page class
│   │   │       │   ├── AmazonPage.java            # Amazon POM
│   │   │       │   ├── EbayPage.java              # eBay POM
│   │   │       │   ├── WalmartPage.java           # Walmart POM
│   │   │       │   ├── LoginPage.java             # Login page POM
│   │   │       │   └── GoogleSearchPage.java      # Google search POM
│   │   │       ├── services/
│   │   │       │   ├── ContentParser.java         # Jsoup-based content parser
│   │   │       │   └── ChatGPTService.java        # ChatGPT service (mock/real)
│   │   │       └── utils/
│   │   │           ├── WaitUtils.java              # Explicit wait utilities
│   │   │           ├── PriceUtils.java             # Price calculation utilities
│   │   │           └── ReportGenerator.java        # Report generation utilities
│   │   └── resources/
│   │       └── login.html                          # Static HTML login page
│   └── test/
│       └── java/
│           └── com/qa/automation/tests/
│               ├── PriceComparisonTest.java       # Price comparison tests
│               ├── LoginTest.java                  # Login tests with browser parameters
│               ├── LoginTestFactory.java           # TestNG Factory implementation
│               └── WebInformationRetrievalTest.java # Web info retrieval tests
├── pom.xml                                         # Maven configuration
├── testng.xml                                      # TestNG suite configuration
└── README.md                                       # This file
```

## Features

### 1. Price Comparison Automation
- Searches for products (e.g., iPhone) across 3 e-commerce sites:
  - Amazon
  - eBay
  - Walmart
- Extracts product prices
- Calculates statistics:
  - Cheapest price
  - Most expensive price
  - Average price
- Generates text-based comparison reports

### 2. Login Automation Tests
- Static HTML login page with JavaScript validation
- TestNG tests for:
  - Successful login with correct credentials
  - Failed login with incorrect credentials
- Cross-browser testing (Chrome and Firefox)
- TestNG Factory pattern for multiple credential combinations

### 3. TestNG Factory Usage
- `@Factory` annotation implementation
- Runs login tests with multiple credential combinations
- Supports both Chrome and Firefox browsers

### 4. Automated Web Information Retrieval
- Takes keyword input (configurable)
- Performs Google search
- Collects first 5 non-ad URLs
- Fetches and parses page content using Jsoup
- Generates summaries using ChatGPT service (mock or real API)
- Creates structured comparison reports

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- Chrome browser installed
- Firefox browser installed (for cross-browser tests)
- Internet connection (for web scraping and e-commerce sites)

## Setup Instructions

1. **Clone or download the project**

2. **Install dependencies:**
   ```bash
   mvn clean install
   ```

3. **WebDriver Management:**
   - The project uses WebDriverManager, which automatically downloads and manages browser drivers
   - No manual driver setup required

4. **Run Tests:**

   **Run all tests:**
   ```bash
   mvn test
   ```

   **Run specific test suite:**
   ```bash
   mvn test -DsuiteXmlFile=testng.xml
   ```

   **Run only login tests:**
   ```bash
   mvn test -DsuiteXmlFile=testng-login-only.xml
   ```

   **Run with custom search keyword:**
   ```bash
   mvn test -Dtest=WebInformationRetrievalTest -Dsearch.keyword="machine learning"
   ```

## Test Execution

### Price Comparison Test
```bash
mvn test -Dtest=PriceComparisonTest
```

### Login Tests (Chrome)
```bash
mvn test -Dtest=LoginTest -Dbrowser=chrome
```

### Login Tests (Firefox)
```bash
mvn test -Dtest=LoginTest -Dbrowser=firefox
```

### Login Factory Tests
```bash
mvn test -Dtest=LoginTestFactory
```

### Web Information Retrieval Test
```bash
mvn test -Dtest=WebInformationRetrievalTest -Dsearch.keyword="your keyword"
```

## Reports

Generated reports are saved in the `reports/` directory:
- `price_comparison_YYYY-MM-DD_HH-mm-ss.txt` - Price comparison reports
- `web_info_YYYY-MM-DD_HH-mm-ss.txt` - Web information retrieval reports

## Design Patterns & Best Practices

### Page Object Model (POM)
- All page interactions are encapsulated in Page Object classes
- Reduces code duplication and improves maintainability

### Explicit Waits
- `WaitUtils` class provides reusable explicit wait methods
- Prevents flaky tests due to timing issues

### WebDriver Factory
- ThreadLocal WebDriver management for parallel execution
- Centralized browser configuration
- Automatic driver management via WebDriverManager

### TestNG Best Practices
- Clear test annotations and priorities
- Parameterized tests for cross-browser testing
- Factory pattern for data-driven testing
- Proper test dependencies and grouping

## ChatGPT Service Configuration

The `ChatGPTService` class currently uses a mock implementation. To use the real OpenAI API:

1. Update `ChatGPTService.java`:
   ```java
   private static final String API_KEY = "your-actual-api-key";
   ```

2. Set `useMock = false` or implement the `callChatGPTAPI()` method with actual HTTP calls to OpenAI API

3. Add HTTP client dependency if needed (e.g., OkHttp, Apache HttpClient)

## Troubleshooting

### Common Issues

1. **WebDriver not found:**
   - WebDriverManager should handle this automatically
   - Ensure Chrome/Firefox browsers are installed

2. **Element not found:**
   - Website structures may change
   - Update selectors in Page Object classes
   - Check if explicit waits are sufficient

3. **Login page not loading:**
   - Ensure `login.html` is in `src/main/resources/`
   - Check file path in `LoginPage.java`

4. **Price extraction fails:**
   - E-commerce sites frequently change their HTML structure
   - Update selectors in respective Page Object classes

## Example Output

### Price Comparison Report
```
============================================================
PRICE COMPARISON REPORT
============================================================
Generated: 2024-01-15 10:30:45

PRODUCT PRICES BY SITE:
------------------------------------------------------------
Amazon                          : $999.00
eBay                            : $950.00
Walmart                         : $1029.00

STATISTICS:
------------------------------------------------------------
Cheapest Price    : $950.00
Most Expensive    : $1029.00
Average Price     : $992.67
============================================================
```

## Future Enhancements

- [ ] Add more e-commerce sites for price comparison
- [ ] Implement real ChatGPT API integration
- [ ] Add screenshot capture on test failures
- [ ] Integrate with CI/CD pipelines
- [ ] Add Allure or ExtentReports for better reporting
- [ ] Implement data-driven testing with Excel/CSV
- [ ] Add API testing capabilities

## License

This project is for educational and testing purposes.

## Author

Senior QA Automation Engineer

