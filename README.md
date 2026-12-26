# Bank Management System

A desktop ATM-style banking application built with **Java Swing** and **MySQL**.
Users can create an account through a multi-step signup, log in with their card
number and PIN, and perform everyday banking transactions from a simple GUI.

## Features

- Multi-step account opening (personal details, additional details, account setup)
- Card number and PIN based login
- Cash deposit
- Cash withdrawal
- Transaction menu to navigate between banking operations

## In Progress

The following screens are being completed next:

- [ ] Balance enquiry
- [ ] Fast cash
- [ ] Mini statement
- [ ] PIN change
- [ ] Amount validation and insufficient-balance checks
- [ ] PreparedStatement-based queries for SQL injection safety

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
│   └── conn.java           # Database connection helper
└── icons/                  # Images used by the GUI
```

## How to Run

1. Install JDK 8 or above and MySQL Server.
2. Create a MySQL database and the required tables (`signup`, `signupTwo`,
   `signupThree`, `login`, `bank`). A ready-to-use schema file is planned.
3. Add the MySQL Connector/J jar to the project classpath.
4. Update the database connection settings in `conn.java` for your local setup.
5. Run `Login.java` to start the application.

## Author

**Karan Kakde** — [github.com/kakdekaran](https://github.com/kakdekaran)
