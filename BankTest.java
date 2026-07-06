public class BankTest {

    public static void main(String[] args) {

        CheckingAccount account =
                new CheckingAccount(
                        "Abdul",
                        "Popalzai",
                        1001,
                        2.5);

        System.out.println("===== Initial Account =====");
        account.displayAccount();

        System.out.println("\nDeposit $500");
        account.deposit(500);
        account.displayAccount();

        System.out.println("\nWithdraw $200");
        account.withdraw(200);
        account.displayAccount();

        System.out.println("\nAttempt to Withdraw $400");
        account.withdraw(400);
        account.displayAccount();

        System.out.println("\n===== Program Finished =====");
    }
}