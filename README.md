# OrangeHRM Automation Testing Project

Selenium WebDriver + TestNG + Page Object Model + Allure, Java 17, Maven.
Site under test: https://opensource-demo.orangehrmlive.com

## Structure
- `base/` – `DriverManager` (ThreadLocal<WebDriver>), `BaseTest`
- `pages/` – page objects and components (explicit waits only)
- `tests/` – the 11 test cases
- `utils/` – `ConfigReader`, `JsonReader`, DataProviders, retry analyzer
- `src/test/resources` – `config.properties`, `testData.json`, `log4j2.xml`, `allure.properties`
- `testng.xml` – `parallel="tests"`, `thread-count="3"`

## Run
```
mvn clean test
mvn clean test -Dheadless=true -Dbrowser=firefox   # overrides config.properties
```

## Allure report
```
mvn test
allure generate allure-results --clean -o allure-report
allure open allure-report
```
Commit `allure-report/`; never commit `allure-results/` (it is in `.gitignore`).
