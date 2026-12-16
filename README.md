# Selenium Web Automation of The Internet

Final project for the **Software Testing** course, School of Artificial Intelligence & Data Management, Badr University in Assiut.

UI test automation of five pages of [The Internet](https://the-internet.herokuapp.com), written in **Java 17** with **Selenium WebDriver 4.25.0**, **JUnit 5.11.0** and **Maven**, developed in **Eclipse** and managed with **Git/GitHub**.

<!-- Before submitting, replace the five member names in the "Team and work allocation" table below. -->

| | |
|---|---|
| Application under test | The Internet, https://the-internet.herokuapp.com |
| Pages covered | `/login`, `/checkboxes`, `/dropdown`, `/javascript_alerts`, `/upload` |
| Test suite | 15 JUnit 5 tests, 3 per page |
| Latest full run | Tests run: 15, Failures: 0, Errors: 0, Skipped: 0 |

## 1. About the website

The Internet is a public practice site published by Sauce Labs and Elemental Selenium. Each page isolates one common web UI behaviour (a login form, a group of checkboxes, a dropdown, JavaScript dialogs, a file upload form) and keeps it deliberately small, so the tests can focus on the interaction itself. It is one of the sites approved for this project in the requirements document, and it is a demo environment: the credentials are published on the login page, no real user data is entered, and no transaction is performed.

## 2. Technology stack

| Component | Version |
|---|---|
| Java | 17 (`maven.compiler.release`) |
| Selenium WebDriver (`selenium-java`) | 4.25.0 |
| JUnit Jupiter | 5.11.0 |
| Apache Maven Surefire Plugin | 3.5.0 |
| Browser | Google Chrome (current stable) |
| IDE | Eclipse (Maven project) |

Selenium 4.25 ships Selenium Manager, so ChromeDriver is resolved automatically. No driver download or `webdriver.chrome.driver` system property is needed.

## 3. Project structure

```
selenium-web-automation/
├── pom.xml
└── src/
    └── test/
        └── java/
            └── tests/
                ├── LoginTest.java          # /login
                ├── CheckboxesTest.java     # /checkboxes
                ├── DropdownTest.java       # /dropdown
                ├── AlertsTest.java         # /javascript_alerts
                └── FileUploadTest.java     # /upload
```

All test classes are in the package `tests` under `src/test/java`, as the requirements ask. Each class holds its own `@BeforeEach` setup, its three `@Test` methods and its `@AfterEach` cleanup.

## 4. Prerequisites

- JDK 17 installed and on `PATH` (`java -version`).
- Apache Maven 3.9 or newer (`mvn -version`).
- Google Chrome installed.
- An internet connection: the tests run against the live public site.

## 5. Setup

Clone the repository:

```bash
git clone https://github.com/Aboleila-Engineer/selenium-web-automation.git
cd selenium-web-automation
```

Import into Eclipse:

1. **File → Import → Maven → Existing Maven Projects**.
2. Select the cloned `selenium-web-automation` folder and click **Finish**.
3. Right-click the project → **Maven → Update Project** (`Alt+F5`), tick *Force Update of Snapshots/Releases*, then **OK**.
4. Confirm the project uses Java 17: right-click the project → **Properties → Java Build Path → Libraries**, and check the JRE is 17.

To check that dependencies resolve and the code compiles, without running the tests:

```bash
mvn clean test-compile
```

## 6. How to run the tests

Run the whole suite:

```bash
mvn test
```

Run a single class:

```bash
mvn test -Dtest=LoginTest
```

Run a single test method:

```bash
mvn test -Dtest=LoginTest#validLoginShowsSecureArea
```

From Eclipse: right-click a test class in the Package Explorer → **Run As → JUnit Test**, or right-click the project → **Run As → Maven test**.

Expected result of a full run:

```
Tests run: 15, Failures: 0, Errors: 0, Skipped: 0
```

Each test opens its own Chrome session and closes it in `@AfterEach`, so the tests are independent and can be run one by one, class by class, or all together, in any order.

## 7. Pages and assigned tests

| # | Page | URL | Test class | Tests |
|---|---|---|---|---|
| 1 | Form Authentication | `/login` | `LoginTest` | `validLoginShowsSecureArea`: valid credentials open the secure area<br>`wrongPasswordShowsError`: a valid username with a wrong password shows the password error<br>`emptyUsernameShowsError`: a blank username shows the username error |
| 2 | Checkboxes | `/checkboxes` | `CheckboxesTest` | `firstCheckboxStartsUnchecked`: checkbox 1 is unchecked on load<br>`clickingFirstCheckboxChecksIt`: one click selects checkbox 1<br>`clickingSecondCheckboxUnchecksIt`: checkbox 2 is selected on load and one click clears it |
| 3 | Dropdown | `/dropdown` | `DropdownTest` | `defaultOptionIsThePlaceholder`: the placeholder is selected on load<br>`selectingOptionOneByText`: "Option 1" can be selected by visible text<br>`selectingOptionTwoByValue`: "Option 2" can be selected by value |
| 4 | JavaScript Alerts | `/javascript_alerts` | `AlertsTest` | `simpleAlertIsAccepted`: a JS alert shows its text and reports acceptance<br>`confirmIsDismissed`: dismissing a JS confirm reports "You clicked: Cancel"<br>`promptAcceptsTypedText`: typed text is echoed in the result paragraph |
| 5 | File Upload | `/upload` | `FileUploadTest` | `chosenFileIsAcceptedByTheInput`: the file input holds the chosen path<br>`uploadingAFileShowsItsName`: the result page shows the uploaded file name<br>`resultPageShowsSuccessHeading`: the result page shows "File Uploaded!" |

## 8. Team and work allocation

| Member | Assigned page | Test class | Git branch | Pull request |
|---|---|---|---|---|
| Member 1 | Form Authentication | `LoginTest` | `feature/login-page` | #1 |
| Member 2 | Checkboxes | `CheckboxesTest` | `feature/checkboxes-pag` | #2 |
| Member 3 | Dropdown | `DropdownTest` | `feature/dropdown-page` | #3 |
| Member 4 | JavaScript Alerts | `AlertsTest` | `feature/alerts-page` | #4 |
| Member 5 | File Upload | `FileUploadTest` | `feature/file-upload-page` | #5 |

`main` holds the integrated project. Each page was developed on its own branch, pushed, opened as a pull request into `main` and merged. The five feature branches are kept in the repository on purpose, as evidence of the workflow.

## 9. Test design: EP and BVA

Test data was taken only from the validation rules visible on the site, as the requirements demand. The site publishes valid credentials on the login page (`tomsmith` / `SuperSecretPassword!`) and states that wrong information shows error messages, but no page publishes a length, range or format limit. Equivalence partitioning is therefore applied to the visible classes on each page (valid and invalid credentials, checked and unchecked state, placeholder and real option, alert type and outcome, file chosen and not chosen), and boundary value analysis is marked **Not Applicable** on all five pages, because no numeric or length limit exists to place a boundary around. The full analysis, with the reason recorded for each page, is in section 4 of the project report.

## 10. Git workflow used

1. Clone the repository and update local `main`.
2. Create one branch per page: `git checkout -b feature/<page>-page`.
3. Implement the three tests for the page, then commit: `git commit -m "<message>"`.
4. Push the branch: `git push -u origin feature/<page>-page`.
5. Open a pull request into `main`, resolve any conflict, then merge it.
6. After all five merges, update `main` and run the full suite: `git checkout main && git pull && mvn test`.

## 11. Notes

- The suite runs against a shared public site, so response times depend on the network and on the site itself. All waits are explicit (`WebDriverWait`, 10 seconds); there is no `Thread.sleep` in the code.
- `FileUploadTest` creates a temporary `.txt` file in `@BeforeEach` and deletes it in `@AfterEach`, so no upload fixture is committed to the repository.
- Compiled output under `target/` is currently tracked in the repository. Adding a `.gitignore` with `target/` would keep the history clean.
