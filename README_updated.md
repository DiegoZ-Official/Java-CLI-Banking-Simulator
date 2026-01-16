Java CLI Banking Simulator

Description: Interactive Java CLI that simulates basic retail banking. Users can create accounts with enforced password rules, log in, and perform deposits, withdrawals, balance checks, and wire transfers between accounts during a session.

Features
- Create accounts with generated account and routing numbers
- Enforce a password policy using pattern checks
- Authenticate users via username and password
- Deposit and withdraw funds with input validation
- Transfer funds between accounts using account number plus routing number
- Scripted test runner that simulates end to end user input

Technical Concepts Used
- Object oriented design (Account, User, transaction utilities)
- Collections (List) for in memory account storage
- Control flow and input validation loops
- Regular expressions for password rules
- Static state for sequential ID generation
- Java standard library I O (Scanner, InputStream)

How It Works
- The program maintains an in memory list of accounts for the current session.
- From the main menu, users can create an account or log in.
- After login, a menu routes actions to transaction helpers that validate input, update balances, and optionally locate a target account for transfers.
- Account state is encapsulated in the Account class, while Transactions centralizes menu input handling and money movement.
