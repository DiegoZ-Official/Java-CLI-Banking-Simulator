//Project 2 CSC3020
//Diego Zamudio
//hh7246
import java.util.List;
import java.util.Scanner;

public class Transactions {
    // DEPOSIT METHOD
    public static void depositMoney(Scanner scanner, Account account) {
        System.out.println("Choose deposit method: 1) Direct Deposit 2) Cash Deposit");
        int choice = getInput(scanner, 2);
        String prompt = choice == 2 ? "Cash amount: " : "Amount: ";
        double amount = getValidAmount(scanner, prompt);
        account.deposit(amount);
        System.out.println("Deposit successful.");
    }

    // WITHDRAW METHOD
    public static void withdrawMoney(Scanner scanner, Account account) {
        System.out.println("Choose withdrawal method: 1) Direct Withdraw 2) Cash Withdraw");
        int choice = getInput(scanner, 2);
        String prompt = choice == 2 ? "Cash amount: " : "Amount: ";
        double amount = getValidAmount(scanner, prompt);

        if (account.checkBalance() >= amount) {
            account.withdraw(amount);
            System.out.println("Withdrawal successful.");
        }
        else {
            System.out.println("ERROR: Insufficient funds. Withdrawal failed.");
        }
    }


    // WIRE TRANSFER METHOD
    public static void wireTransfer(Scanner scanner, List<Account> accounts, Account loggedInAccount) {
        System.out.println("Wire Transfer Menu:");
        System.out.println("1.) Direct Deposit");
        System.out.println("2.) Direct Withdraw");
        int choice = getInput(scanner, 2);

        System.out.print("Enter the target account number: ");
        int targetAccNum = scanner.nextInt(); // Get the target account number
        scanner.nextLine(); // Consume the newline left after the integer input

        System.out.print("Enter the target routing number: ");
        int targetRoutingNum = scanner.nextInt(); // Get the target routing number
        scanner.nextLine(); // Consume the newline left after the integer input

        Account targetAccount = findAccountByNumberAndRouting(targetAccNum, targetRoutingNum, accounts);
        if (targetAccount == null) {
            System.out.println("ERROR: Target account not found.");
            return;
        }

        // Amount Verification
        double amount = getValidAmount(scanner, "Please provide amount: ");
        if (choice == 1) {
            // DIRECT DEPOSIT
            if (loggedInAccount.checkBalance() >= amount) {
                loggedInAccount.withdraw(amount);
                targetAccount.deposit(amount);
                System.out.println("Direct deposit successful.");
            }
            else {
                System.out.println("ERROR: Insufficient funds for the transfer.");
            }
        }
        else if (choice == 2) {
            // DIRECT WITHDRAW
            if (targetAccount.checkBalance() >= amount) {
                targetAccount.withdraw(amount);
                loggedInAccount.deposit(amount);
                System.out.println("Direct withdraw successful.");
            }
            else {
                System.out.println("ERROR: Insufficient funds in the target account.");
            }
        }
    }


    // AMOUNT VERIFICATION METHOD
    private static double getValidAmount(Scanner scanner, String message) {
        double amount = 0.0;
        boolean valid = false;
        while (!valid) {
            System.out.print(message);
            if (scanner.hasNextDouble()) {
                amount = scanner.nextDouble();
                if (amount > 0) {
                    valid = true;
                }
                else {
                    System.out.println("ERROR: Amount must be greater than zero. Please try again.");
                }
            }
            else {
                System.out.println("ERROR: Invalid input. Please enter a valid amount.");
                scanner.next();
            }
        }
        scanner.nextLine();
        return amount;
    }

    // INPUT VERIFICATION METHOD
    public static int getInput(Scanner scanner, int maxOption) {
        int choice = 0;
        boolean validInput = false;
        while (!validInput) {
            System.out.print("Enter number to proceed: ");
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                if (choice >= 1 && choice <= maxOption) {
                    validInput = true;
                }
                else {
                    System.out.println("ERROR: Invalid choice. Please select a valid option.");
                }
            }
            else {
                System.out.println("ERROR: Invalid input. Please enter a number.");
                scanner.next();
            }
        }
        scanner.nextLine();
        return choice;
    }

    // ACCOUNT NUMBER VERIFICATION METHOD
    private static Account findAccountByNumber(int accountNumber, List<Account> accounts) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accountNumber) {
                return acc;
            }
        }
        return null;
    }

    // ACCOUNT AND ROUTING NUMBER VERIFICATION METHOD
    private static Account findAccountByNumberAndRouting(int accountNumber, int routingNumber, List<Account> accounts) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accountNumber && acc.getRoutingNumber() == routingNumber) {
                return acc;
            }
        }
        return null;
    }
}
