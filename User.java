//Project 2 CSC3020
//Diego Zamudio
//hh7246
public class User {
    private String username;
    private String password;
    private Account account;

    //Create new user
    public User(String username, String password) {
        this.username = username; // Initialize username
        this.password = password; // Initialize password
    }

    public String getUsername() {
        return username;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    //CREDENTIAL CHECKER
    public boolean isValidCredentials(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    //PASSWORD VALIDATION
    public boolean isValidPassword(String password) {
        return password.length() >= 12 &&
                password.matches(".*[A-Z].*") &&
                password.matches(".*\\d.*\\d.*") &&
                password.matches(".*[!@#$%^&*()].*[!@#$%^&*()].*");
    }

}
