# Bank Management System

A desktop ATM-style banking application built with **Java Swing** and **MySQL**.
Users can create an account through a multi-step signup, log in with their card
number and PIN, and perform everyday banking transactions from a simple GUI.

## Features

- Multi-step account opening (personal details, additional details, account setup)
  with account-type validation; a successful signup returns to the login screen
- Card number and PIN based login
- All database queries use `PreparedStatement` with bound parameters
  (login, signup, deposit and withdrawal), so user input is never joined
  into SQL text and SQL injection through the forms is blocked
- Cash deposit with positive whole-number amount validation
- Cash withdrawal with amount validation and an insufficient-balance check,
  so an account cannot be overdrawn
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
| IDE      | VS Code / Eclipse |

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
│   ├── Icons.java          # Loads GUI images from the classpath or src/icons
│   └── conn.java           # Database connection helper
└── icons/                  # Images used by the GUI
```

## How to Run

1. Install **JDK 24** and MySQL Server. In VS Code or Eclipse, make sure the
   project uses JDK 24 (the `.classpath` file already points to JavaSE-24).
2. Create a `lib` folder in the project root and put these two JAR files in it
   (they are not committed to GitHub; both are available on Maven Central):
   - `mysql-connector-java-8.0.28.jar` (Maven coordinates
     `mysql:mysql-connector-java:8.0.28`)
   - `jcalendar-tz-1.3.3-4.jar` (Maven coordinates
     `com.luuuis:jcalendar-tz:1.3.3-4`)

   The `.classpath` file already references them with the relative paths
   `lib/mysql-connector-java-8.0.28.jar` and `lib/jcalendar-tz-1.3.3-4.jar`,
   so no machine-specific path needs to be edited.
3. Run `database/schema.sql` in MySQL to create the `bankmanagementsystem`
   database and its tables (`signup`, `signuptwo`, `signupThree`, `login`,
   `bank`).
4. Copy `config.example.properties` to `config.properties` in the project root
   and fill in your local MySQL username and password there.
   `config.properties` is git-ignored, so your credentials never reach
   GitHub. Alternatively, set the `DB_URL`, `DB_USER` and `DB_PASSWORD`
   environment variables.
5. Run `Login.java` (main class `bank.management.system.Login`) from the
   project root to start the application. In VS Code, the committed
   `.vscode/launch.json` already puts `src` and both `lib` JARs on the run
   classpath, so the Run button works once the JARs and `config.properties`
   are in place. The GUI images in `src/icons` are loaded automatically; no
   manual copying is needed.

## Author

**Karan Kakde** — [github.com/kakdekaran](https://github.com/kakdekaran)
