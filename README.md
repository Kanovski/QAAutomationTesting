QA Automation Testing Project (TestNG + Selenium WebDriver)
## Project Overview
-   Author: Teodor Todorov Kanovski
-   Website Under Test: http://training.skillo-bg.com:4300/posts/all
-   Page Object Model
-   Framework: Maven + TestNG + Selenium WebDriver
- Execution Time: ~4 minutes 40 seconds (minimum)
- Precondition: Non-registered (guest) user
________________________________________
```
QA_AutomationTesting
│
├── src
│   ├── main
│   │   └── java
│   │       └── org.tedo
│   │           └── Pages
│   │               ├── BasePage.java
│   │               ├── HeaderPage.java
│   │               └── HomePage.java
│
│   └── test
│       └── java
│           ├── Listener
│           │   └── TestListener.java
│           └── org.tedo.Tests
│               ├── BaseTest.java
│               └── HomeTest.java
│
└── target
```
# Technologies Used
•	Java
•	Maven
•	TestNG
•	Selenium WebDriver
________________________________________
# Test Design
•	  Page Object Model (POM) is implemented:
o	  BasePage – common reusable methods
o	  HeaderPage, HomePage – page-specific logic
•	  Test Classes:
o	  BaseTest – setup and teardown (WebDriver initialization)
o	  HomeTest – actual test scenarios
________________________________________
# Test Listener
A custom TestNG listener (TestListener) is implemented to:
•	Track test execution
•	Capture failures
•	Enhance reporting
________________________________________
# Failure Handling
•	  Screenshots are automatically taken on test failure
•	  Stored in:
   /FailureScreenshots
•	Helps with debugging and reporting issues quickly
________________________________________
# How to Run Tests
1.	Clone the repository
2.	Navigate to the project root
3.	Run:
      mvn clean test
________________________________________
# Key Features
•	  Clean Page Object Model structure
•	  Centralized WebDriver management
•	  Automatic failure screenshot capture
•	  TestNG listener integration
•	  Scalable and maintainable design

