# Maven Installation Guide for Windows

## Method 1: Manual Installation (Recommended)

### Step 1: Download Maven
1. Visit the official Maven download page: https://maven.apache.org/download.cgi
2. Download the **Binary zip archive** (e.g., `apache-maven-3.9.5-bin.zip`)
3. Extract the zip file to a location like `C:\Program Files\Apache\maven`

### Step 2: Set Environment Variables

1. **Open System Properties:**
   - Press `Win + X` and select "System"
   - Click "Advanced system settings"
   - Click "Environment Variables"

2. **Add MAVEN_HOME:**
   - Under "System variables", click "New"
   - Variable name: `MAVEN_HOME`
   - Variable value: `C:\Program Files\Apache\maven` (or your Maven installation path)
   - Click "OK"

3. **Update PATH:**
   - Find "Path" in System variables and click "Edit"
   - Click "New" and add: `%MAVEN_HOME%\bin`
   - Click "OK" on all dialogs

### Step 3: Verify Installation

1. **Open a new Command Prompt or PowerShell** (important: close and reopen if already open)
2. Run:
   ```bash
   mvn -version
   ```
3. You should see output like:
   ```
   Apache Maven 3.9.5
   Maven home: C:\Program Files\Apache\maven
   Java version: 11.0.x
   ```

## Method 2: Using Chocolatey (Easier)

If you have Chocolatey package manager installed:

```powershell
choco install maven
```

Then verify:
```bash
mvn -version
```

## Method 3: Using Scoop

If you have Scoop package manager installed:

```powershell
scoop install maven
```

Then verify:
```bash
mvn -version
```

## Prerequisites

Before installing Maven, ensure you have:

1. **Java JDK 11 or higher** installed
   - Check with: `java -version`
   - If not installed, download from: https://www.oracle.com/java/technologies/downloads/
   - Or use OpenJDK: https://adoptium.net/

2. **JAVA_HOME environment variable set:**
   - Variable name: `JAVA_HOME`
   - Variable value: `C:\Program Files\Java\jdk-11` (or your JDK path)
   - Add `%JAVA_HOME%\bin` to PATH

## Troubleshooting

### Issue: "mvn is not recognized"
**Solution:**
- Ensure PATH includes `%MAVEN_HOME%\bin`
- Close and reopen your terminal/command prompt
- Verify MAVEN_HOME is set correctly

### Issue: "JAVA_HOME is not set correctly"
**Solution:**
- Set JAVA_HOME to your JDK installation directory (not JRE)
- Ensure JAVA_HOME points to the JDK folder, not the bin folder
- Example: `C:\Program Files\Java\jdk-11` (not `C:\Program Files\Java\jdk-11\bin`)

### Issue: "Unsupported major.minor version"
**Solution:**
- Ensure you have Java 11 or higher
- Update JAVA_HOME to point to a newer JDK version

## Quick Verification Commands

After installation, verify everything works:

```bash
# Check Java version
java -version

# Check Maven version
mvn -version

# Check environment variables
echo %JAVA_HOME%
echo %MAVEN_HOME%
```

## Next Steps

Once Maven is installed:

1. Navigate to the project directory:
   ```bash
   cd C:\Users\kivan\OneDrive\Desktop\testOdevi
   ```

2. Install project dependencies:
   ```bash
   mvn clean install
   ```

3. Run tests:
   ```bash
   mvn test
   ```

## Alternative: Use Maven Wrapper (No Installation Needed)

If you prefer not to install Maven globally, you can use Maven Wrapper. However, for this project, installing Maven is recommended as it's already configured to use standard Maven commands.

---

**Need Help?** If you encounter any issues, check:
- Java is installed and JAVA_HOME is set
- Maven is in your PATH
- You've restarted your terminal after setting environment variables

