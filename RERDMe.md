# Bank Account Management Console

A simple Java console application that allows users to create bank accounts, deposit money, withdraw money, and view account information.

This project was developed as an internship assignment to practice Java fundamentals, Object-Oriented Programming (OOP), Java Collections, and basic control flow.

## Features

- **Open Account:** Create new bank accounts with automatically generated account numbers.
- **Deposit:** Deposit money into an existing account.
- **Withdraw:** Withdraw money with balance validation.
- **Find Account:** Search for an account using its account number.
- **List Accounts:** Display all registered accounts and their current balances.
- **Input Validation:** Reject invalid amounts, blank account names, and invalid menu selections.
- **Insufficient Balance Protection:** Prevent withdrawals that exceed the available balance.

## Technologies

- Java 25
- Maven
- Java Collections Framework (`List`, `ArrayList`)
- Java Scanner
- Git

## Project Structure

```text
account-management/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── banking/
│   │               ├── Account.java
│   │               ├── Bank.java
│   │               └── Main.java
│   │
│   └── test/
│
├── .gitignore
├── pom.xml
└── README.md
```

## Application Design

The application contains three main classes:

### 1. Account

Responsible for managing individual account information and balance operations.

**Properties:**
- `accountNumber`
- `holderName`
- `balance`

**Methods:**
- `deposit(double amount)`
- `withdraw(double amount)`
- `getAccountNumber()`
- `getHolderName()`
- `getBalance()`

The Account class validates deposit and withdrawal requests before modifying the balance.

### 2. Bank

Responsible for managing multiple bank accounts.

**Methods:**
- `openAccount(String holderName)`
- `findAccount(String accountNumber)`
- `listAccounts()`

The Bank class uses an `ArrayList<Account>` to store accounts in memory and generates unique account numbers.

### 3. Main

Responsible for the console user interface.

It uses `Scanner` to receive user input, a `while` loop to maintain the application menu, and a `switch` statement to process user selections.

## Getting Started

### Prerequisites

Make sure you have installed:

- JDK 25
- Apache Maven
- IntelliJ IDEA (optional)

### Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/account-management.git
```

Navigate to the project directory:

```bash
cd account-management
```

### Compile the Application

```bash
mvn clean compile
```

### Run the Application

```bash
java -cp target/classes com.banking.Main
```

Alternatively, open the project in IntelliJ IDEA and run the `Main.java` class.

## Application Menu

When the application starts, the following menu is displayed:

```text
================================
     BANK ACCOUNT MANAGEMENT
================================
1. Open Account
2. Deposit
3. Withdraw
4. List Accounts
5. Exit
================================
Choose an option:
```

### Example Usage

Open a new account:

```text
Choose an option: 1

--- OPEN NEW ACCOUNT ---
Enter account holder name: John Smith

Account created successfully!
Account Number: ACC0001
Holder Name: John Smith
Initial Balance: $0.00
```

Deposit money:

```text
Choose an option: 2

--- DEPOSIT MONEY ---
Enter account number: ACC0001
Enter amount: 1000

Deposit successful!
New Balance: $1000.00
```

Withdraw money:

```text
Choose an option: 3

--- WITHDRAW MONEY ---
Enter account number: ACC0001
Enter amount: 300

Withdrawal successful!
Remaining Balance: $700.00
```

Insufficient balance:

```text
Choose an option: 3

--- WITHDRAW MONEY ---
Enter account number: ACC0001
Enter amount: 800

Withdrawal rejected. Insufficient balance.
```

## Testing Checklist

- [ ] Open multiple bank accounts.
- [ ] Verify account numbers are generated correctly.
- [ ] Deposit a valid amount.
- [ ] Withdraw a valid amount.
- [ ] Attempt to withdraw more than the available balance.
- [ ] Reject zero and negative deposit amounts.
- [ ] Reject zero and negative withdrawal amounts.
- [ ] Search for an invalid account number.
- [ ] Enter an invalid menu option.
- [ ] Verify that the application continues running until Exit is selected.

## Limitations

- Account information is stored in memory using ArrayList.
- All account information is lost when the application terminates.
- The application uses `double` for monetary calculations to satisfy the assignment requirements. Production financial applications should use `BigDecimal` for monetary precision.
- This project is a beginner-level console application and is not intended for real banking transactions.


**Author:** [Chun Kim]

**Project:** Bank Account Management Console

**Purpose:** Java programming internship assignment