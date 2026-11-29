
🏦 SmartBank Management System (Console Prototype)
==================================================

📌 Overview
============
SmartBank is a console-based banking system prototype built in Java to demonstrate Object-Oriented Programming (OOP) principles and industry best practices.

This project simulates a real-world banking application with customer management, account operations, transactions, loan processing, and reports.
It is designed as a Maven project so it can be easily extended into a Spring Boot + Database enterprise system.

🎯 Features
===========
Customer Management

Register new customer with KYC verification

Update customer details

View customer profile

Account Management

Open Savings/Current accounts

Close accounts

View account details

Transactions

Deposit funds (cash, cheque, online)

Withdraw funds (rules per account type)

Transfer funds

View transaction history

Loan Services

Loan eligibility check

Apply for a loan

View repayment schedule

Reports & Audit

Daily audit reports via nested static class

List all accounts

List all customers

🛠 Tech Stack
=============
Language: Java 17

Build Tool: Maven

Architecture: OOP Principles

Encapsulation, Inheritance, Polymorphism, Abstraction

Interfaces, Composition, Generics & Collections

Custom Exceptions

Static Members, Nested Classes

📂 Project Structure
=====================
smartbank-console/
 ├── src/main/java/com/smartbank/
 │    ├── app/             → ConsoleApp (main runner), TestRunner
 │    ├── model/           → Entities (Customer, Account, Transaction…)
 │    ├── service/         → BankService (abstract), SmartBankService
 │    ├── interfaces/      → KYCVerification, LoanEligible
 │    ├── exception/       → Custom exceptions
 │    └── util/            → AccountNumberGenerator, BankReports
 ├── src/test/java/        → Unit tests (optional, with JUnit)
 ├── docs/uml.puml         → UML diagram
 ├── sample/output.txt     → Example console output
 ├── pom.xml               → Maven configuration
 └── README.md             → Project documentation

🚀 Getting Started

✅ Prerequisites
================
JDK 17+ installed

Eclipse IDE or IntelliJ IDEA

Apache Maven (comes with IDE if using Eclipse/IntelliJ)

▶️ Running the App in Eclipse
-----------------------------

Import project:

File → Import → Maven → Existing Maven Project

Select the folder containing pom.xml

Update Maven:

Right-click project → Maven → Update Project…

Run the app:

Open ConsoleApp.java

Right-click → Run As → Java Application

Console menu will appear

▶️ Running with Maven (command line)
-----------------------------------
# build project
mvn clean package

# run console app
java -cp target/smartbank-console-1.0.0.jar com.smartbank.app.ConsoleApp

# run automated test cases
java -cp target/smartbank-console-1.0.0.jar com.smartbank.app.TestRunner

📊 Sample Console Output
=========================
====== SmartBank Menu ======
1. Register Customer & Open Account
2. Deposit Funds
3. Withdraw Funds
4. Transfer Funds
5. View Account Details
6. View Customer Profile
7. Generate Audit Report
8. Exit


Example:

Input: 1
Customer ID: 1
Name:Rushi
Email: rushi@mail.com
KYC Verified: true
Account Type: savings
Initial Balance: 5000

Output: Account Opened → Account{accountNo=SB1001, customer=Alice, balance=5000.0}

📝 Future Enhancements
=======================

Add persistence with Hibernate/JPA + MySQL

Expose REST APIs using Spring Boot

Implement JWT authentication & Spring Security

Deploy on Docker/Kubernetes as microservices


⚠️ Common Obstacles & Fixes
===========================

1. Maven Dependencies Not Downloading
-------------------------------------

Symptom: Red errors like “package org.junit does not exist” or cannot resolve symbol.

Cause: Maven didn’t download the required libraries.

Solution:

Right-click project → Maven → Update Project… → check Force Update of Snapshots/Releases → OK.

If still failing → delete .m2/repository (Maven cache) and update again.

2. src/test/java Errors (JUnit missing)
-------------------------------------

Symptom: Errors inside AppTest.java.

Cause: JUnit dependency not present in pom.xml.

Solution:

Either delete src/test/java if not writing tests.

Or add this in pom.xml:

<dependency>
    <groupId>junit</groupId>
    <artifactId>junit</artifactId>
    <version>4.13.2</version>
    <scope>test</scope>
</dependency>

3. main method not found
-------------------------
Symptom: When running, Eclipse says “Error: Main method not found”.

Cause: Running the wrong class (e.g., test or model class).

Solution:

Always run ConsoleApp.java (inside src/main/java/com/smartbank/app).

Right-click → Run As → Java Application.

4. Java Version Mismatch
--------------------------
Symptom: Compilation error like “source release 17 requires target release 17”.

Cause: Eclipse workspace JDK ≠ Maven JDK settings.

Solution:

In Eclipse: Window → Preferences → Java → Installed JREs → set JDK 17.

In pom.xml:

<properties>
  <maven.compiler.source>17</maven.compiler.source>
  <maven.compiler.target>17</maven.compiler.target>
</properties>

5. Console App Doesn’t Run Properly
-------------------------------------
Symptom: Menu doesn’t appear or input stuck.

Cause: Scanner input not flushed or wrong run configuration.

Solution:

Use Scanner scanner = new Scanner(System.in); only once (don’t re-create).

Run in Console mode, not JUnit mode.

6. ClassNotFoundException when running with Maven
--------------------------------------------------
Symptom: Running via command line: “Could not find or load main class”.

Cause: Wrong command.

Solution:

# correct way
=================
mvn clean package
java -cp target/smartbank-console-1.0.0.jar com.smartbank.app.ConsoleApp

7. README.md Not Rendering

Symptom: README looks like plain text in Eclipse.

Solution:

Install Markdown Editor/Viewer Plugin (Eclipse Marketplace → “Markdown Text Editor”).

Or preview in GitHub / VS Code (supports Markdown out of the box).

8. UML Diagrams Not Opening

Symptom: uml.puml file not recognized.

Solution:

Install PlantUML plugin in Eclipse (Help → Eclipse Marketplace → PlantUML).

Then right-click → Show UML Diagram.

✅ Pro Tip

When something breaks:

Clean Project → Right-click project → Maven → Update Project → Project → Clean.

Check Console logs (bottom panel).

Google the exact error message — 99% someone already faced it.


👨‍💻 Author
---------

Rushikesh Vedpathak
(Developed as part of OOP Mega Assignment, Infosys Bootcamp–style prototype)


