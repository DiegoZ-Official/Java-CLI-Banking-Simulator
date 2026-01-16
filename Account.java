//Project 2 CSC3020
//Diego Zamudio
//hh7246
public class Account {
    private static int accountCounter = 0;
    private int accountNumber;
    private static int routingCounter = 0;
    private int routingNumber;


    private String accountHolderName;
    private User currentUser;
    private double balance;

    //Create new account
    public Account(String accountHolderName) {
        this.accountHolderName = accountHolderName; //NAME
        this.accountNumber = ++accountCounter;  //ACCOUNT NUMBER
        this.routingNumber = ++routingCounter;  //ROUTING NUMBER
        this.balance = 0.0;//BALANCE
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public int getRoutingNumber() {
        return routingNumber;
    }

    public User getUser() {
        return currentUser;
    }

    public void setUser(User user) {
        this.currentUser = user;
    }

    //DEPOSIT METHOD
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposit of " + amount + " successful.");
    }

    //WITHDRAW METHOD
    public void withdraw(double amount) {
        //Amount available
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal of " + amount + " successful.");
        }

        //Amount unavailable
        else {
            System.out.println("Insufficient funds. Withdrawal failed.");
        }
    }

    //BALANCE METHOD
    public double checkBalance() {
        return balance;
    }
}
