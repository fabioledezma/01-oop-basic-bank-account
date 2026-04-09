public class Main {

    public static void main(String[] args) {

        Customer fabio = new Customer(
                "Fabio Ledezma",
                "fabioledezma@gmail.com",
                "3007880000"
        );

        Account account = new Account("12345", 0.0, fabio);

        System.out.println("Customer: " + account.getCustomer().getName());
        System.out.println("Initial balance: " + account.getBalance());

        // Withdraw (fail)
        if (!account.withdraw(20000)) {
            System.out.println("Withdrawal failed: insufficient funds or invalid amount");
        }

        // Deposit
        if (account.deposit(50000)) {
            System.out.println("Deposit successful");
        }

        // Withdraw (success)
        if (account.withdraw(30000)) {
            System.out.println("Withdrawal successful");
        }

        // Invalid deposit
        if (!account.deposit(-1)) {
            System.out.println("Deposit failed: invalid amount");
        }

        System.out.println("\n=== Final Account State ===");
        System.out.println(account);

        // Default account
        Account defaultAccount = new Account();
        System.out.println("\n=== Default Account ===");
        System.out.println(defaultAccount);
    }
}