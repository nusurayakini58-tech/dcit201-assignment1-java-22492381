// Name: ABDUL NUSURA YAKINI
// Student ID: 22492381
// Question 1: Encapsulation

public class WalletTest {

    public static void main(String[] args) {

        MoMoWallet wallet1 = new MoMoWallet(
            "Abdul Nusura Yakini", "0241234567", "1234"
        );

        MoMoWallet wallet2 = new MoMoWallet(
            "Ama Mensah", "0559876543", "5678"
        );

        System.out.println("===== MOBILE MONEY WALLET TEST =====");

        System.out.println("\n1. Valid Deposit:");
        System.out.println("Deposit GHS 6000: " + wallet1.deposit(6000));

        System.out.println("\n2. Invalid Deposit:");
        System.out.println("Deposit GHS -500: " + wallet1.deposit(-500));

        System.out.println("\n3. Withdrawal with Wrong PIN:");
        System.out.println("Withdraw GHS 500: " +
            wallet1.withdraw(500, "9999"));

        System.out.println("\n4. Successful Withdrawal:");
        System.out.println("Withdraw GHS 1000: " +
            wallet1.withdraw(1000, "1234"));

        System.out.println("\n5. Transfer Between Wallets:");
        System.out.println("Transfer GHS 2000: " +
            wallet1.transfer(wallet2, 2000, "1234"));

        System.out.println("\n6. Withdrawal Larger Than Balance:");
        System.out.println("Withdraw GHS 10000: " +
            wallet1.withdraw(10000, "1234"));

        System.out.println("\n7. Withdrawal Breaking Daily Limit:");
        System.out.println("Withdraw GHS 3000: " +
            wallet1.withdraw(3000, "1234"));

        System.out.println("\n8. PIN Change:");
        System.out.println("Change PIN: " +
            wallet1.changePin("1234", "4321"));

        System.out.println("Withdraw using new PIN: " +
            wallet1.withdraw(500, "4321"));

        System.out.println("\n9. Invalid Phone Number:");

        try {
            MoMoWallet invalidWallet = new MoMoWallet(
                "Invalid User", "1234567890", "1111"
            );

            System.out.println("Wallet created: " + invalidWallet);

        } catch (IllegalArgumentException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        System.out.println("\n===== FINAL WALLET DETAILS =====");

        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("\nWallet 1 Transactions: " +
            wallet1.getTransactionCount());

        System.out.println("Wallet 2 Transactions: " +
            wallet2.getTransactionCount());
    }
}