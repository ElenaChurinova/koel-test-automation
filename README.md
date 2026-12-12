# Koel Music App — Java Selenium Test Automation Framework

Automated UI tests for the Koel music application ([qa.koel.app](https://qa.koel.app/)), built with Java and Selenium WebDriver during TestPro QA Automation training (2024). The project demonstrates framework design, not just passing tests: locators separated from tests with the Page Object Model, separate Smoke and Regression suites, parallel execution, and plain-English Cucumber scenarios that non-coders can read.

## Tech stack

- Java
- Selenium WebDriver
- TestNG
- Cucumber (BDD)
- Page Object Model (POM)
- Gradle
- WebDriverManager
- Selenium Grid / LambdaTest (cloud execution)

## What is covered

- **Test classes:** `LoginTests`, `AllSongsTests`, `PlaylistsTests`, `ProfileTests`
- **Page classes:** `LoginPage`, `HomePage`, `ProfilePage`, built on `BasePage` / `BaseTest`
- **Login:** valid login, incorrect password, non-existing email, empty fields — covered both as TestNG tests and as Cucumber scenarios; negative cases are data-driven with a TestNG `@DataProvider`
- **Songs & playlists:** play a song (double-click, hover, and context-menu), add a song to a playlist, create, rename, and delete a playlist
- **Profile:** change profile theme and profile name, using randomly generated (UUID) names so tests never collide

## Framework features

- **Cross-browser:** `BaseTest.pickBrowser()` selects the browser from a system property — Chrome (default), Firefox, Microsoft Edge, or Safari
- **Remote execution:** the same tests can run on a Selenium Grid (`grid-chrome`, `grid-firefox`, `grid-edge`) or in the LambdaTest cloud (`cloud`), using `RemoteWebDriver` with desired capabilities
- **Parallel-safe driver:** the WebDriver instance is held in a `ThreadLocal`, so parallel TestNG methods each get their own browser session
- **Waits & actions:** explicit waits (`WebDriverWait` + `ExpectedConditions`) and the Selenium `Actions` class for hover, double-click, and context-click

## Test suites

- `Smoke.xml` — critical methods only (login success, play song, add song to playlist, create/delete playlist, change profile name)
- `Regression.xml` — all four test classes
- Both suites are configured with `parallel="methods"` and `thread-count="2"` in TestNG

## Cucumber layer

- `LoginTests.feature` + `LoginStepDefinitions`
- Covers the successful login and the negative cases (wrong password, non-existing email, empty fields), with parameterized steps and an `@After` hook that closes the browser
- Purpose: scenarios read in plain English, so anyone can see what is tested, while the automation underneath is real Selenium code

## How to run

Prerequisites: JDK and Chrome installed. The project includes the Gradle wrapper, so no separate Gradle install is needed.

```
./gradlew test
```

This runs the suite configured in `build.gradle` (`TestNG.xml` by default). To run the Smoke or Regression suite instead, uncomment the corresponding `suites` line in the `test` block of `build.gradle`:

```
// suites "src/test/resources/Smoke.xml"
// suites "src/test/resources/Regression.xml"
```

To choose a browser, pass the `browser` system property, for example `./gradlew test -Dbrowser=firefox`. Supported values: `firefox`, `MicrosoftEdge`, `Safari`, `grid-chrome`, `grid-firefox`, `grid-edge`, and `cloud` (LambdaTest); with no property, tests run in local Chrome.

The tests run against the public Koel demo at `https://qa.koel.app/`. Login credentials and cloud access keys in the code are placeholders — replace them with your own Koel demo account and LambdaTest credentials before running.

## Project structure

```
├── build.gradle
├── README.md
└── src
    └── test
        ├── java
        │   ├── AllSongsTests.java
        │   ├── LoginTests.java
        │   ├── PlaylistsTests.java
        │   ├── ProfileTests.java
        │   ├── BaseTest.java
        │   ├── CucumberRunner.java
        │   ├── pages/              LoginPage, HomePage, ProfilePage, BasePage
        │   └── stepDefinitions/    LoginStepDefinitions
        └── resources
            ├── Smoke.xml
            ├── Regression.xml
            ├── TestNG.xml
            └── features/           LoginTests.feature
```

## Author

**Elena Churinova** — QA Engineer | Manual & Automation Testing | Java · Selenium · TestNG · Cucumber

- GitHub: [github.com/ElenaChurinova](https://github.com/ElenaChurinova)
- LinkedIn: [linkedin.com/in/elenachurinova](https://www.linkedin.com/in/elenachurinova)
