# Employee Management

Java 17+, Spring Boot, Thymeleaf, JDBC (JdbcTemplate), MySQL, Spring Security.

## Run on Windows
1. Install JDK 17 or 21, Maven 3.9+, MySQL Server. Start MySQL.
2. Open this folder in VS Code. In PowerShell run:
```powershell
$env:DB_USER="root"
$env:DB_PASSWORD="YOUR_MYSQL_PASSWORD"
$env:APP_PASSWORD="Demo@12345"
mvn spring-boot:run
```
3. Open http://localhost:8080. Login admin / Demo@12345. Change APP_PASSWORD for non-demo use. The database user must be allowed to create the database and tables.
4. Optional: after first start, open MySQL Workbench, select `employee_management` and execute demo-data.sql once.

## Build
`mvn clean package` then `java -jar target/employee-management-1.0.0.jar` with the same environment variables.

## Demo
Create a department, then create an employee using the department ID. Search by employee name, edit salary, open Reports, and delete a test employee. Verify that deleting a referenced department is blocked.

## Scope and limitations
Single administrator account configured via environment variables; no public signup. Forms use Spring Security CSRF protection, SQL parameters and database foreign keys. Reports are on-screen, not PDF exports. Local demo only; deployment requires HTTPS, managed credentials and additional testing. Source generated without a Maven/MySQL integration run.
