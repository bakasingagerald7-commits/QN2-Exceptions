public class BankAccount {

    private double balance;

    public BankAccount(double openingBalance) {
        this.balance = openingBalance;
    }

    public void withdraw(double amount) throws InsufficientFundsException {

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive.");
        }

        if (amount > balance) {
            throw new InsufficientFundsException(
                "Insufficient funds. Requested: " + amount +
                ", Available balance: " + balance
            );
        }

        balance -= amount;
    }

    public double getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000.0);

        System.out.println("Opening balance: " + account.getBalance());

        try {
            account.withdraw(250.0);
            System.out.println("Withdrawal successful.");
            System.out.println("Current balance: " + account.getBalance());

            account.withdraw(900.0);
            System.out.println("Withdrawal successful.");
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Final balance: " + account.getBalance());
    }
}
