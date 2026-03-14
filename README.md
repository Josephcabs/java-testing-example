# Java Maven QA Demo

## File Tree

```text
.
├── pom.xml
├── README.md
└── src
    └── test
        ├── java
        │   └── demo
        │       ├── BrowserHelper.java
        │       ├── GoogleNavigationJUnitTest.java
        │       ├── cucumber
        │       │   └── GoogleNavigationSteps.java
        │       └── fitnesse
        │           └── GoogleNavigationFixture.java
        └── resources
            ├── features
            │   └── google-navigation.feature
            └── fitnesse
                └── GoogleNavigationSuite.wiki
```

## Run

```bash
mvn test
```

If Maven cannot use `~/.m2` in a restricted environment, run:

```bash
mvn -Dmaven.repo.local=.m2 test
```

The JUnit test uses Selenium with ChromeDriver from WebDriverManager and opens `https://www.google.com`.

The FitNesse example page content is in `src/test/resources/fitnesse/GoogleNavigationSuite.wiki`.
