public class Account {

    private String accountNumber;
    private double balance;
    private Customer customer;

    public Account() {
        this("00000", 0.0,
                new Customer("Default Name", "default@email.com", "000000000"));
    }

    public Account(String accountNumber, double balance, Customer customer) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.customer = customer;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public double getBalance() {
        return balance;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    @Override
    public String toString() {
        return String.format(
                "Account Number: %s%nBalance: %.2f%n%s",
                accountNumber, balance, customer
        );
    }
}
