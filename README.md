# ATM Interface – Oasis Infobyte Java Development (Task 3)

## Objective
A console-based ATM simulation built in Java using Object-Oriented Programming. Users can log in with a User ID and PIN, view transaction history, withdraw, deposit, transfer funds, and quit.

## Technologies
- Java
- Scanner for console input
- ArrayList for transaction history
- HashMap for account lookup
- Object-Oriented Programming (encapsulation, classes, objects, constructors)

## Project structure
```text
Task3-ATM-Interface/
├── Main.java
├── ATM.java
├── Account.java
├── Transaction.java
├── Bank.java
├── README.md
└── screenshots/
```

## How to run
1. Install a JDK.
2. Open a terminal in this project folder.
3. Compile all Java files:
   ```bash
   javac *.java
   ```
4. Run the application:
   ```bash
   java Main
   ```

## Sample login accounts
| User ID | PIN | Account holder | Opening balance |
|---|---|---|---:|
| user101 | 1234 | Abhinaya | Rs. 10,000.00 |
| user102 | 5678 | Rahul | Rs. 5,000.00 |

These are demonstration credentials only. They are not connected to a real bank.

## Features
1. Login with User ID and PIN; access is denied after three incorrect attempts.
2. Transaction history for the current program session.
3. Withdrawal with balance validation.
4. Deposit with positive-amount validation.
5. Transfer to another existing account; both accounts are updated and both transaction logs are recorded.
6. Quit with a goodbye message.
7. Invalid menu choices and non-numeric amounts are handled.

## OOP concepts demonstrated
- **Encapsulation:** account and transaction fields are private.
- **Abstraction:** ATM operations are separated into methods.
- **Classes and objects:** five classes divide the program responsibilities.
- **Collections:** ArrayList stores transaction history; HashMap stores accounts.
- **Control flow:** loops, if/else and switch-case handle program logic.

## Testing checklist
- Correct login works.
- Three incorrect login attempts deny access.
- Deposit increases the balance.
- Withdrawal decreases the balance.
- Withdrawal above available balance displays `Insufficient Funds`.
- Transfer updates sender and recipient balances.
- Transfer is recorded in both accounts' transaction histories.
- Transaction History displays transactions.
- Invalid amount and menu inputs do not crash the program.
- Quit displays a goodbye message.

## Limitations
- This is an educational simulation, not a real banking application.
- Accounts and transactions are stored in memory and reset when the program exits.
- PINs are sample values and are not stored securely; do not use real banking credentials.
- No database, network connection, or real money movement is involved.
