
# SonarQube Java Lab Project :(Maven)

A deliberately small Java project with **bugs**, **code smells**, **security hotspots**, and **tests** so you can learn SonarQube/SonarCloud end‑to‑end.

## What you'll learn
- Running local analysis with the **SonarScanner for Maven** (`mvn sonar:sonar`)
- Enabling **JaCoCo** test coverage and seeing it in SonarQube
- Understanding **Issues** (Bugs, Vulnerabilities, Code Smells) and **Security Hotspots**
- Seeing **Duplications**, **Code Coverage**, and **Quality Gate** status

## Prereqs
- Java 17+ (or 11+, but pom is set to 17)
- Maven 3.8+
- A running SonarQube server (local Docker is fine) **or** a SonarCloud project

## Quick start (local SonarQube)
1) Start SonarQube locally (example via Docker):
   ```bash
   docker run -d --name sonarqube -p 9000:9000 sonarqube:latest
   ```
   Wait until UI responds on http://localhost:9000 (default login admin/admin on first run).

2) Create a project in SonarQube and generate a token.

3) In this repo root, run tests and analysis (replace `YOUR_TOKEN`):
   ```bash
   mvn -B -DskipTests=false clean verify              -Dsonar.host.url=http://localhost:9000              -Dsonar.login=YOUR_TOKEN              sonar:sonar
   ```

4) Open your project in SonarQube to review issues, hotspots, coverage and duplications.

## Quick start (SonarCloud)
1) Create a project on https://sonarcloud.io and get a token.
2) Run:
   ```bash
   mvn -B -DskipTests=false clean verify              -Dsonar.organization=YOUR_ORG_KEY              -Dsonar.projectKey=YOUR_PROJECT_KEY              -Dsonar.login=YOUR_TOKEN              -Dsonar.host.url=https://sonarcloud.io              sonar:sonar
   ```

## Project layout
- **parent POM** with JaCoCo configured
- **library** module with flawed utilities
- **app** module with a simple CLI/HTTP snippet containing intentional issues
- **unit tests** with coverage
- **sonar-project.properties** (optional; Maven properties also work)
- **GitHub Actions** workflow for CI analysis (optional)

## Intentional issues in code (so Sonar has something to show)
- Hardcoded credentials / secret-like strings
- SQL concatenation → potential SQL Injection
- Ignoring exceptions, broad catch, empty catch block
- Unclosed resources (pre-Java 7 style)
- Redundant code & duplicate blocks
- Null dereference risk
- Weak cryptography (MD5)
- Insecure random for security context

## Commands you’ll use often
```bash
# Run tests + coverage only
mvn clean verify

# Run Sonar analysis (local server)
mvn sonar:sonar -Dsonar.host.url=http://localhost:9000 -Dsonar.login=YOUR_TOKEN

# Run with verbose logs
mvn -X sonar:sonar -Dsonar.login=YOUR_TOKEN
```

## Notes
- The repo intentionally contains anti-patterns. Do **not** copy to production.
- After exploring, try fixing issues and compare before/after in SonarQube.

