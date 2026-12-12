# Feedback Management System

A beginner-friendly Java + HTML feedback web application. It does not require a database.

## Features
- Enter a name
- Select a rating from 1 to 5
- Add comments
- Submit the form and view a confirmation page

## Technology
- HTML and CSS
- Java Servlet (Jakarta Servlet 6)
- Maven
- Apache Tomcat 10.1+
- Jenkins

## Requirements
- JDK 17 or later
- Maven 3.8+
- Apache Tomcat 10.1+

## Build the WAR file
Open a terminal in this project folder and run:

```bash
mvn clean package
```

The WAR file will be created at:

```text
target/FeedbackManagementSystem.war
```

## Run on Tomcat
1. Copy `target/FeedbackManagementSystem.war` into Tomcat's `webapps` folder.
2. Start Tomcat.
3. Open `http://localhost:8080/FeedbackManagementSystem/` in your browser.

## Upload to GitHub
Create a new empty GitHub repository, then run these commands from this project folder
(replace the URL with your own repository URL):

```bash
git init
git add .
git commit -m "Add Feedback Management System"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
git push -u origin main
```

## Jenkins
Create a Pipeline job connected to your GitHub repository and select **Pipeline script
from SCM** with **Git**. The included `Jenkinsfile` runs `mvn clean package` and archives
the generated WAR file. Configure a Jenkins Maven installation named `Maven`, or change
the name in the Jenkinsfile to match your configured Maven tool.

## Note
This beginner version does not save submissions permanently. Feedback is processed and
shown in the confirmation page only. A database or file storage can be added in a future
version.
