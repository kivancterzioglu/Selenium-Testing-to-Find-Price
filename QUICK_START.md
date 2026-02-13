# Quick Start Guide

## Prerequisites Check
- ✅ Java 11+ installed (`java -version`)
- ✅ Maven installed (`mvn -version`)
- ✅ Chrome browser installed
- ✅ Firefox browser installed (optional, for cross-browser tests)

## Setup (One-time)

1. **Navigate to project directory:**
   ```bash
   cd testOdevi
   ```

2. **Install dependencies:**
   ```bash
   mvn clean install
   ```

## Running Tests

### 1. Price Comparison Test
```bash
mvn test -Dtest=PriceComparisonTest
```
**What it does:**
- Searches for "iPhone" on Amazon, eBay, and Walmart
- Extracts prices from each site
- Calculates cheapest, most expensive, and average prices
- Generates a report in `reports/` directory

### 2. Login Tests (Chrome)
```bash
mvn test -Dtest=LoginTest -Dbrowser=chrome
```

### 3. Login Tests (Firefox)
```bash
mvn test -Dtest=LoginTest -Dbrowser=firefox
```

### 4. Login Factory Tests (Multiple Credentials)
```bash
mvn test -Dtest=LoginTestFactory
```
**What it does:**
- Tests multiple credential combinations
- Runs on both Chrome and Firefox
- Uses TestNG @Factory annotation

### 5. Web Information Retrieval Test
```bash
mvn test -Dtest=WebInformationRetrievalTest -Dsearch.keyword="artificial intelligence"
```
**What it does:**
- Performs Google search with the keyword
- Collects first 5 non-ad URLs
- Fetches and parses content from each URL
- Generates summaries (using mock ChatGPT service)
- Creates a comparative report

### 6. Run All Tests
```bash
mvn test
```

## Expected Output Locations

- **Test Reports:** `target/surefire-reports/`
- **Price Comparison Reports:** `reports/price_comparison_*.txt`
- **Web Info Reports:** `reports/web_info_*.txt`

## Troubleshooting

### Issue: WebDriver not found
**Solution:** WebDriverManager handles this automatically. Ensure Chrome/Firefox are installed.

### Issue: Tests fail with element not found
**Solution:** Website structures change frequently. Update selectors in Page Object classes.

### Issue: Login page not loading
**Solution:** Ensure `login.html` exists in `src/main/resources/`

### Issue: Maven build fails
**Solution:** 
```bash
mvn clean
mvn install
```

## Test Credentials

**Valid Login:**
- Username: `admin`
- Password: `password123`

**Invalid Logins:**
- Any other combination will fail

## Notes

- The ChatGPT service uses a **mock implementation** by default
- To use real OpenAI API, update `ChatGPTService.java` with your API key
- E-commerce site selectors may need updates if sites change their HTML structure
- Reports are generated in the `reports/` directory (created automatically)

