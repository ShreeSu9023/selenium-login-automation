# Selenium + Java Login Automation with Jenkins

Automated login tests for https://the-internet.herokuapp.com/login (a public practice site).

**Stack:** Java 17, Selenium 4, TestNG, Maven, Page Object Model, Jenkins

## Test cases
| ID | Scenario | Expected |
|---|---|---|
| TC01 | Valid username and password | You logged into a secure area! |
| TC02 | Invalid username | Your username is invalid! |
| TC03 | Invalid password | Your password is invalid! |
| TC04 | Both fields empty | Your username is invalid! |

## Run locally
Needs JDK 17+, Maven and Chrome.

    mvn clean test                  # opens Chrome
    mvn clean test -Dheadless=true  # runs in background

## Push to GitHub
Git is already initialised with a first commit on `main`. Create an empty repo on github.com, then:

    git remote add origin https://github.com/<your-username>/selenium-login-automation.git
    git push -u origin main

## Run in Jenkins
1. Install plugins: Pipeline, Git, JUnit.
2. Manage Jenkins > Tools: add a JDK named `JDK17` and Maven named `Maven3`.
3. Make sure Chrome is installed on the Jenkins machine.
4. New Item > Pipeline > Pipeline script from SCM > Git > paste the repo URL, branch `*/main`, script path `Jenkinsfile`.
5. Click Build Now. After the first run, Jenkins checks for new commits every 5 minutes.
