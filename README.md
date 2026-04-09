[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/8Sw7cq8n)

# Mini Banking App
# Overview
The Mini Banking App is a console-based banking simulation written in Java, designed to demonstrate key object-oriented programming concepts such as inheritance, encapsulation, abstraction, and modular design. The application allows customers to manage accounts and perform basic banking operations, while admins can manage accounts and view system-wide statistics.
This project is an educational application suitable for Java learning, algorithm practice, and system design exposure.

# Features
# Customer Features
* Sign Up: Create a new account (CIBC ACCOUNT) with a unique account number starting with 610 and a 4-digit PIN.
* Login: Secure login with account number and PIN verification.
* View Balance: Display the current account balance.
* Deposit: Add funds to the account.
* Withdraw: Withdraw funds with insufficient-funds validation.
* Transfer Funds: Transfer funds to another account, with recipient validation and transaction history logging.
* Transaction History: View a detailed transaction list including deposits, withdrawals, transfers, and failed transactions.
* Logout: Exit the customer menu safely.
Admin Features
* Admin Login: Secure admin authentication with a preset PIN.
* Create Account: Create new customer accounts with default bank CIBC.
* View All Accounts: Display all accounts in a neatly formatted table.
* Search Accounts: Search for accounts by owner name.
* Balance Graph: Display a graphical representation of account balances.
* Logout: Exit the admin menu safely.

# Architecture & Design
The project follows a modular architecture:
Packages
1. model
    * AccountModel: Represents a customer account including owner, balance, and transactions.
    * TransactionModel: Represents a single transaction with timestamp, type, and amount.
2. service
    * BankService: Core banking logic including account creation, transfers, and transaction recording.
    * AuthService: Handles secure login for customers and admin authentication.
3. ui
    * CustomerMenuUI: Customer-facing console interface.
    * AdminMenuUI: Admin-facing console interface.
    * TableUI: Helper for formatting accounts into tables.
    * GraphUI: Helper for displaying balances in a simple bar graph.
    * ColorsUI: ANSI color codes for a visually enhanced console experience.
4. util
    * InputValidationHelperUtil: Helper methods for validating user input.
    * TransactionType: Enum for transaction types (DEPOSIT, WITHDRAW, TRANSFER, FAILED).
    * ScreenUtil: Miscellaneous utilities for console formatting.

# Interaction Flow
1. Main.java displays the main menu with Customer Sign Up, Customer Login, Admin Login (unlockable via secret code), and Exit.
2. CustomerMenuUI handles all customer-specific operations:
    * Input validation and transaction recording are handled via BankService.
3. AdminMenuUI handles administrative operations:
    * Admin authentication is handled via AuthService.
    * Accounts management and data visualization are done through BankService, TableUI, and GraphUI.

# Table Layout

```
+--------------+----------------+---------+
| ID           | Owner          | Balance |
+--------------+----------------+---------+
| 6100000001   | Kingsley       | 1200.50  |
| 6100000002   | Queen          | 500.00 |
| 6100000003   | Wendy          | 300.75  |
+--------------+----------------+---------+
```

* ID corresponds to the unique account number.
* Balance is shown with 2 decimal precision.
* Admin can view all accounts in this format using TableUI.

Balance Graph Example

# ACCOUNT BALANCE GRAPH

```
Kingsley  ======================= 1200.50
Queen     =============           500.00
Wendy     ========                300.75
```

* Each "=" represents $100 for scaling.
* Graph is colored using ANSI codes via ColorsUI (cyan for owner, green for bars).

# Setup & Installation
Requirements
* Java 8 or later
* Maven (optional for dependency management)
* Console/terminal environment
Steps
1. Clone the repository:

git clone <repository-URL>
cd mini-banking-app

1. Compile the project:

javac -d bin src/com/bptn/mini_banking_app/*.java src/com/bptn/mini_banking_app/model/*.java src/com/bptn/mini_banking_app/service/*.java src/com/bptn/mini_banking_app/ui/*.java src/com/bptn/mini_banking_app/util/*.java

1. Run the application:

java -cp bin com.bptn.mini_banking_app.Main


# Testing
Test Coverage
The application includes JUnit 5 tests covering:
* BankService:
    * Account creation
    * Deposit and withdrawal
    * Transfers with insufficient funds
    * Transaction history logging
* AuthService:
    * Admin login
    * Customer login (3 attempts)
* Integration tests:
    * Customer signup → login → deposit → withdraw → transfer
    * Admin account creation and viewing
Run Tests

mvn test

Or run *Test.java files in your IDE.

# MOCK ACCOUNTS
   ## Mock Accounts for Transfers

These are example accounts added for testing transfers between banks:

```java
// CIBC
bank.mockAccounts(new AccountModel("6101234567", "King", "0000"));

// TD
bank.mockAccounts(new AccountModel("5129876543", "Jeff", "0000"));

// BMO
bank.mockAccounts(new AccountModel("3145556666", "Aquib", "0000"));
```

## Admin Credentials

Use the following details to access the admin page:

```text
Admin page unlock command: unlock123
Admin pin: 1234
```

# Notes
* Account numbers are 10-digit numeric strings with bank-specific prefixes.
* Mock accounts can be added for testing transfers without allowing login access.
* Failed transfers due to insufficient funds are recorded in transaction history.
* Admin actions bypass PIN authentication; customers cannot access other accounts.

# Future Enhancements
* Persist data using file storage or database.
* Add interest calculation for accounts.
* Add a GUI interface for enhanced usability.
* Add unit tests for UI classes using System.setIn and System.setOut.

# License
This project is open-source and free to use under the MIT License.
