# Automation Rules

## Naming Conventions

### Test Script Names
- Format: `TCID_TestCaseSummary`
- Example: `TC001_LoginWithValidCredentials`, `TC015_VerifyDashboardWidgets`

### Precondition Script Names
- Format: `PRE_FetchDataForTestName`
- Example: `PRE_FetchDataForLoginTest`

### Class Names
- PascalCase: `LoginPageFunctions`, `DashboardPage`

### Method Names
- camelCase: `enterUsername()`, `verifyPageTitle()`

### Page Object Variables
- camelCase ending with Page suffix in context: `loginPage`, `dashboardPage`

## Data Management

### Constants Declaration
- All locators, URLs, and static test values must be constants
- No hardcoded strings in scripts

### Data Flow Hierarchy
1. Test Plan Parameter (runtime)
2. Excel/CSV file (test data)
3. Constants class
4. Function parameter

### Variable Naming
- **ALL_CAPS** for sensitive data: `USER_NAME`, `PASSWORD`
- **camelCase** for general data: `expectedTitle`, `productName`

## Wait Constants

ALWAYS use named constants for timeouts — NEVER hardcode values:

```java
public static final Integer TIMEOUT_SHORT = 10;
public static final Integer TIMEOUT_MEDIUM = 30;
public static final Integer TIMEOUT_LONG = 60;
public static final Integer TIMEOUT_EXTENDED = 120;
```

Usage: `await(WaitConstants.TIMEOUT_MEDIUM)` — never `await(30)`

## Code Quality Standards

### Formatting
- Always use braces `{}` for conditionals (even single-line)
- Space around binary operators: `int result = a + b;`
- Method names immediately followed by parentheses: `clickButton()`
- Keywords followed by space: `if (condition) {`

### Import Management
- Use specific imports, avoid wildcards (`import package.*`)
- Remove unused imports
- Organize alphabetically by package

### Documentation
- JavaDoc for all public methods
- Inline comments for complex logic
- Clear, descriptive method names

## Screenshots & Logging

### Screenshots At:
- Critical interaction points (clicks, submissions)
- Validation/verification areas
- On test failure (mandatory)
- Naming: `LoginSuccess.png`, `FormSubmitted.png`

### Logging At:
- Navigation steps
- Before/after assertions
- Data fetching and validation
- Errors and exceptions

## Security Standards

- NEVER store credentials in source code
- Use environment variables or secure parameter injection
- No tokens, passwords, or API keys in committed files

## NON-NEGOTIABLE RULES

1. NEVER hardcode wait/timeout values
2. NEVER commit credentials to source control
3. ALWAYS use proper naming conventions
4. ALWAYS include JavaDoc for public methods
5. ALWAYS capture screenshots on failures
6. ALWAYS verify files compile before committing
