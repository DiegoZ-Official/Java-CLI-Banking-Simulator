//Project 2 CSC3020
//Diego Zamudio
//hh7246
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Account> accounts = new ArrayList<>();

        // Infinite loop to display menu
        while (true) {
            System.out.println("Main Menu:");
            System.out.println("1.) Create Account");
            System.out.println("2.) Log In");
            System.out.println("3.) Exit");

            int choice = Transactions.getInput(scanner, 3);

            // Switch case for user choices
            switch (choice) {
                case 1:
                    createAccount(scanner, accounts);
                    break;
                case 2:
                    login(scanner, accounts);
                    break;
                case 3:
                    System.out.println("Thank you for choosing our bank, have a nice day!");
                    System.exit(0);
                    break;
            }
        }
    }

    private static void createAccount(Scanner scanner, List<Account> accounts) {
        // Create Account
        System.out.print("Enter username: ");
        String username = scanner.nextLine(); // USERNAME
        boolean validPassword = false;
        String password = ""; // PASSWORD

        while (!validPassword) {
            System.out.println("Password must be at least 12 characters long, include one uppercase letter, two numbers, and two special characters (!@#$%^&*()).");
            System.out.print("Enter password: ");
            password = scanner.nextLine();
            validPassword = isValidPassword(password);
            if (!validPassword) {
                System.out.println("ERROR: Password does not meet the requirements. Please try again.");
            }
        }

        Account newAccount = new Account(username); // NEW ACCOUNT
        User user = new User(username, password); // ASSIGN CREDENTIALS
        newAccount.setUser(user);
        accounts.add(newAccount);
        System.out.println("Account created successfully!");
        System.out.println("Account Number: " + newAccount.getAccountNumber()); // ASSIGN ACCOUNT NUMBER
        System.out.println("Routing Number: " + newAccount.getRoutingNumber()); // ASSIGN ROUTING NUMBER
    }

    private static void login(Scanner scanner, List<Account> accounts) {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        Account account = null;

        // Check accounts list
        for (Account acc : accounts) {
            // FIND MATCHING ACCOUNTS AND VERIFY CREDENTIALS
            if (acc.getUser() != null && acc.getUser().getUsername().equals(username) && acc.getUser().isValidCredentials(username, password)) {
                account = acc;
                break;
            }
        }

        // Account not found
        if (account != null) {
            loggedInMenu(scanner, account, accounts);
        } else {
            System.out.println("ERROR: Login failed. Username or password incorrect.");
        }
    }

    // LOGGED IN MENU METHOD
    public static void loggedInMenu(Scanner scanner, Account account, List<Account> accounts) {
        while (true) {
            // LOGGED IN MENU
            System.out.println("\nLogged In Menu:");
            System.out.println("1.) Deposit Money");
            System.out.println("2.) Withdraw Money");
            System.out.println("3.) Check Balance");
            System.out.println("4.) Wire Transfer");
            System.out.println("5.) Log Out");

            int choice = Transactions.getInput(scanner, 5);
            // Switch case for user choices
            switch (choice) {
                case 1:
                    Transactions.depositMoney(scanner, account);
                    break;

                case 2:
                    Transactions.withdrawMoney(scanner, account);
                    break;

                case 3:
                    System.out.println("Your current balance is: " + account.checkBalance());
                    break;


                case 4:
                    Transactions.wireTransfer(scanner, accounts, account);
                    break;

                case 5:
                    // LOG OUT
                    return;
            }
        }
    }

    // PASSWORD VERIFICATION METHOD
    public static boolean isValidPassword(String password) {
        return password.length() >= 12 && // 12 CHARACTERS LONG
                password.matches(".*[A-Z].*") && // ONE UPPER CASE LETTER
                password.matches(".*\\d.*\\d.*") && // TWO NUMBERS
                password.matches(".*[!@#$%^&*()].*[!@#$%^&*()].*"); // TWO SPECIAL CHARACTERS
    }
}
