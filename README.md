# Playwright + Java + TestNG + Maven (Data-Driven) Framework

## Run
    mvn clean test                                   # uses config.properties
    mvn clean test -Dbrowser=firefox -Dheadless=true # override config
    mvn clean test -DsuiteXmlFile=testng.xml

## One-time: install browsers
    mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="install"
(Playwright also downloads them automatically on first run.)

## Layout
- `src/main/java/.../config`     config reader (properties + -D overrides)
- `src/main/java/.../factory`    ThreadLocal Playwright/Browser/Context/Page
- `src/main/java/.../pages`      Page Objects
- `src/main/java/.../models`     test-data POJOs
- `src/main/java/.../utils`      JSON reader etc.
- `src/main/java/.../listeners`  screenshot on failure
- `src/test/java/.../base`       BaseTest
- `src/test/java/.../dataproviders` TestNG @DataProviders
- `src/test/java/.../tests`      test classes
- `src/test/resources/testdata`  JSON test data
