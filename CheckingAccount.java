public class CheckingAccount extends BankAccount {

    private double interestRate;
    private static final double OVERDRAFT_FEE = 30.0;

    public CheckingAccount(String firstName, String lastName,
                           int accountID, double interestRate) {

        super(firstName, lastName, accountID);
        this.interestRate = interestRate;
    }

    public void withdraw(double amount) {
        Transaction.withdraw(this, amount, OVERDRAFT_FEE);
    }

    public void displayAccount() {

        System.out.println("\nChecking Account Information");
        System.out.println("----------------------------");
        System.out.println("Name: " + getFirstName() + " " + getLastName());
        System.out.println("Account ID: " + getAccountID());
        System.out.printf("Balance: $%.2f%n", getBalance());
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("----------------------------");
    }
}