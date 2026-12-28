# Enterprise Banking & Transaction Management System

A Java console application for managing bank accounts, recording deposits and withdrawals, viewing transaction history, and saving account data to a local text file.
This project was developed as an internship assignment to practice Java fundamentals, Object-Oriented Programming (OOP), Java Collections, enums, and basic file handling.

## Features

### 1. Account Management
- Create multiple bank accounts.
- Automatically generate unique account numbers.
- Find accounts using account numbers.
- List all registered accounts and their current balances.
- Validate account holder names.

### 2. Transaction Management
- Deposit money into an account.
- Withdraw money from an account.
- Validate transaction amounts.
- Prevent withdrawals exceeding the available balance.
- Record successful deposits and withdrawals.
- Display transaction statements in chronological order.
- Record transaction timestamps using `LocalDateTime`.

### 3. File Storage
- Save account information and balances to `accounts.txt`.
- Save transaction history and timestamps.
- Load accounts and transaction history when the application starts.
- Preserve account information between application executions.
- Handle missing and corrupted data files without crashing.

## Technologies

- Java 25
- Apache Maven
- Java Collections Framework (`List`, `ArrayList`, `HashMap`)
- Java Enum
- `LocalDateTime`
- `BufferedReader`
- `BufferedWriter`
- Git and GitHub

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
│   │               ├── Main.java
│   │               ├── Transaction.java
│   │               ├── TransactionType.java
│   │               └── FileStorage.java
│   │
│   └── test/
│
├── .gitignore
├── pom.xml
├── README.md
└── accounts.txt (generated at runtime)
```

## Application Design

### 1. Account

Represents an individual bank account.

**Properties:**
- `accountNumber`
- `holderName`
- `balance`
- `transactions`

**Responsibilities:**
- Maintain account information and balance.
- Deposit and withdraw money.
- Maintain its own transaction history.
- Print account statements.

Each Account contains a `List<Transaction>` to maintain its transaction history. This demonstrates composition between classes.

### 2. Bank

Responsible for managing multiple bank accounts.

**Responsibilities:**
- Open new accounts.
- Generate account numbers.
- Find existing accounts.
- List registered accounts.
- Restore account-number sequencing after loading saved accounts.

Uses `ArrayList<Account>` to manage accounts in memory.

### 3. Transaction

Represents an individual financial transaction.

**Properties:**
- `type`
- `amount`
- `timestamp`

Each transaction records its type, amount, and creation timestamp.

### 4. TransactionType

An enum defining the supported transaction categories:

- `DEPOSIT`
- `WITHDRAWAL`

### 5. FileStorage

Responsible for persistent data storage.

**Responsibilities:**
- Save accounts and transactions using `BufferedWriter`.
- Load accounts and transactions using `BufferedReader`.
- Restore original transaction timestamps.
- Handle invalid file records through exception handling.

### 6. Main

Provides the console user interface and connects the application components.

Uses:
- `Scanner` for user input.
- `while` loop for the application menu.
- `switch` statement for menu operations.

It loads saved data on startup and saves current data when the user exits.

## Getting Started

### Prerequisites

- JDK 25
- Apache Maven
- IntelliJ IDEA (optional)

### Clone the Repository

```bash
git clone https://github.com/chun-kim-dev/BankPulse.git
```

Navigate to the project directory:

```bash
cd account-management
```

### Compile and Package

```bash
mvn clean package
```

### Run the Application

```bash
java -cp target/classes com.banking.Main
```

Alternatively, open the project in IntelliJ IDEA and run `Main.java`.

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
5. Account Statement
6. Exit
================================
Choose an option to perform operation:
```

## Data Persistence

The application stores account information and transaction history in a plain text file named `accounts.txt`.

Example:

```text
ACC0001,John,900.0
TXN,ACC0001,DEPOSIT,1000.0,2026-12-27T09:00:00
TXN,ACC0001,WITHDRAWAL,100.0,2026-12-27T09:30:00
```

The file contains:

- Account number
- Account holder name
- Current account balance
- Transaction type
- Transaction amount
- Transaction timestamp

**Application lifecycle:**

1. On startup, the application loads saved accounts and transaction history.
2. During execution, account changes are maintained in memory.
3. When the user selects Exit, the application saves all current accounts and transactions to `accounts.txt`.

Missing or corrupted data files are handled without crashing the application. The bank starts with zero accounts when loading fails.

## Testing

The following scenarios were manually tested:

- [x] Create multiple bank accounts.
- [x] Generate unique account numbers.
- [x] Deposit valid amounts.
- [x] Withdraw valid amounts.
- [x] Reject zero and negative transaction amounts.
- [x] Reject withdrawals exceeding the available balance.
- [x] Display all registered accounts.
- [x] Record successful transactions.
- [x] Display transaction history in chronological order.
- [x] Display statements for accounts without transactions.
- [x] Persist account information after restarting.
- [x] Persist transaction history and timestamps.
- [x] Restore account-number sequencing after restarting.
- [x] Handle missing data files.
- [x] Handle corrupted data files.
- [x] Continue running after invalid menu selections.

## Design Considerations

- **Encapsulation:** Account properties are private, and balance changes are controlled through account methods.
- **Composition:** Each Account owns its transaction history.
- **Enums:** TransactionType restricts transaction categories.
- **Collections:** ArrayList manages multiple accounts and transactions.
- **File I/O:** BufferedReader and BufferedWriter provide plain text file storage.
- **Exception Handling:** File access and invalid data errors are handled using try/catch.

## Limitations

- Account information is stored in a local text file rather than a database.
- Data is persisted when the user exits the application.
- Changes made during execution may be lost if the application terminates unexpectedly before saving.
- The simple comma-separated format does not support commas in account holder names.
- The application uses `double` for monetary calculations to satisfy the assignment requirements. Production financial applications should use `BigDecimal`.
- This is a beginner-level learning application and is not intended for real banking transactions.

**Author:** [Chun Kim]

**Project:** Enterprise Banking & Transaction Management System

**Purpose:** Java programming internship assignment