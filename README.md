Bank Management System

This is a simple full-stack banking web application I built using Java, Spring Boot, Spring Data JPA, and MySQL to practice backend REST APIs and database integration.

What it does

* Create Account: Opens a new account with an initial deposit (requires at least ₹500).
* Check Balance: Fetches the account holder's name and current balance using their Account ID.
* Deposit: Adds money to an existing account and updates the balance in MySQL.
* Withdraw: Deducts money from an account, with a check to make sure the balance never drops below ₹500.

Tech Used

* Backend: Java, Spring Boot, Spring Web, Spring Data JPA
* Database: MySQL
* Frontend: HTML, CSS, JavaScript (Fetch API)

Setup & Run

1. Start Apache and MySQL in XAMPP, then create a database named bank_db.
2. Check src/main/resources/application.properties and update the MySQL username/password if needed.
3. Run BankManagementApplication.java.
4. Go to http://localhost:8081 in your browser.
