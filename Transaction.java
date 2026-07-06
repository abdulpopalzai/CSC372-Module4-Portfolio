public class Transaction {

    public static void deposit(BankAccount account, double amount) {

        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than zero.");
            return;
        }

        account.addBalance(amount);

        System.out.printf("Deposit: $%.2f%n", amount);
        System.out.printf("Current Balance: $%.2f%n", account.getBalance());
    }

    public static void withdraw(BankAccount account,
                                double amount,
                                double overdraftFee) {

        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
            return;
        }

        if (amount > account.getBalance()) {

            System.out.println("Overdraft fee of $30 has been assessed.");

            account.deductBalance(amount + overdraftFee);

        } else {

            account.deductBalance(amount);

        }

        System.out.printf("Current Balance: $%.2f%n", account.getBalance());
    }
}