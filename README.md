# OrangeHRM UI Automation (Selenium + TestNG)

This project automates the OrangeHRM demo site login and dashboard flows using Java, Selenium WebDriver, and TestNG.

## What’s covered
1. **Login**: valid login and invalid/required field errors.
2. **Dashboard**: header visibility and widget presence after successful login.

## Tech stack
- **Java 22**
- **Selenium WebDriver 4.43.0**
- **TestNG 7.11.0**
- **Maven**

## Project structure
```
src/test/java
├─ base
│  ├─ BasePage.java       // common WebDriver helpers + explicit waits
│  └─ BaseTest.java       // WebDriver setup/teardown + app navigation
├─ pages
│  ├─ LoginPage.java      // login page locators + actions
│  └─ DashboardPage.java  // dashboard page locators + checks
└─ tests
   ├─ LoginTests.java
   └─ dashboard/DashboardTests.java
```

## Practices & patterns followed
- **Page Object Model (POM)**: page-specific locators and actions are encapsulated in `pages`.
- **Single Responsibility**: tests only orchestrate flows and assertions; page classes handle UI interaction.
- **Explicit waits**: `BasePage` uses `WebDriverWait` for element visibility.
- **Reusable setup/teardown**: `BaseTest` centralizes driver lifecycle and app navigation.

## How to run
### IDE (recommended for beginners)
Run tests with **TestNG**:
- IntelliJ: right‑click test class → **Run** (TestNG icon)
- Eclipse: right‑click → **Run As → TestNG Test**

### Maven
```
mvn -q test
```

## Notes
- The demo site URL: `https://opensource-demo.orangehrmlive.com/web/index.php/auth/login`
- Make sure **Google Chrome** is installed. Selenium Manager will download the matching driver automatically.
