# Bank Management System

A desktop ATM-style banking application built with **Java Swing** and **MySQL**.
Users can create an account through a multi-step signup, log in with their card
number and PIN, and perform everyday banking transactions from a simple GUI.

## Features

- Multi-step account opening (personal details, additional details, account setup)
- Card number and PIN based login
- Cash deposit
- Cash withdrawal
- Fast Cash withdrawal with fixed amounts and balance check
- Balance enquiry
- Mini statement showing the last five transactions
- PIN change with validation, updating all account records consistently
- Transaction menu to navigate between banking operations

## Tech Stack

| Layer    | Technology        |
|----------|-------------------|
| Language | Java              |
| GUI      | Java Swing (AWT)  |
| Database | MySQL (JDBC)      |
| IDE      | Eclipse           |

## Project Structure

```
src/
├── bank/management/system/
│   ├── Login.java          # Card number + PIN login screen
│   ├── SignupOne.java      # Signup page 1: personal details
│   ├── SignupTwo.java      # Signup page 2: additional details
│   ├── SignupThree.java    # Signup page 3: account type, card & PIN generation
│   ├── Transactions.java   # Main transaction menu
│   ├── Deposit.java        # Cash deposit screen
│   ├── withdrawl.java      # Cash withdrawal screen
│   ├── FastCash.java       # Fast Cash fixed-amount withdrawal screen
│   ├── BalanceEnquiry.java # Balance enquiry screen
│   ├── MiniStatement.java  # Mini statement screen
│   ├── PinChange.java      # PIN change screen
│   └── conn.java           # Database connection helper
└── icons/                  # Images used by the GUI
```

## How to Run

1. Install JDK 8 or above and MySQL Server.
2. Run `database/schema.sql` in MySQL to create the `bankmanagementsystem`
   database and its tables (`signup`, `signuptwo`, `signupThree`, `login`,
   `bank`).
3. Add the MySQL Connector/J jar to the project classpath.
4. Copy `config.example.properties` to `config.properties` and fill in your
   local MySQL username and password. `config.properties` is git-ignored, so
   your credentials never reach GitHub. Alternatively, set the `DB_URL`,
   `DB_USER` and `DB_PASSWORD` environment variables.
5. Run `Login.java` to start the application.

## Author

**Karan Kakde** — [github.com/kakdekaran](https://github.com/kakdekaran)
