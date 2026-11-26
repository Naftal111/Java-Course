package Week9;

// ============================================================
// CUSTOM EXCEPTION
// ============================================================
// We extend 'Exception' (a checked exception), which forces the
// programmer to handle it with try-catch or declare it with throws.
class InsufficientFundsException extends Exception {

    private double amount;

    public InsufficientFundsException(String message, double amount) {
        super(message); // Pass the message to the parent Exception class.
        this.amount = amount;
    }

    // Returns the missing amount.
    public double getShortfall() {
        return amount;
    }
}

// ============================================================
// DOMAIN CLASS
// ============================================================
class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    // 'throws' declares that this method might throw the checked exception.
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            double shortfall = amount - balance;

            // Manually throw the custom exception.
            throw new InsufficientFundsException(
                    "Withdrawal failed. Insufficient funds.", shortfall);
        }

        balance -= amount;
        System.out.println("Successfully withdrew: KSh " + amount);
    }
}

// ============================================================
// MAIN CLASS
// ============================================================
// This program demonstrates custom exceptions in a banking scenario.
public class BankingSystem {

    public static void main(String[] args) {

        BankAccount account = new BankAccount(5000.0);
        System.out.println("Current Balance: KSh " + account.getBalance());

        // try-catch is required because withdraw() declares a checked exception.
        try {
            System.out.println("\nAttempting to withdraw KSh 10,000...");
            account.withdraw(10000.0); // Triggers the exception
        } catch (InsufficientFundsException e) {
            System.out.println("TRANSACTION DECLINED!");
            System.out.println("Error Message: " + e.getMessage());
            System.out.println("You are short by: KSh " + e.getShortfall());
        }

        System.out.println("\nChecking final balance: KSh " + account.getBalance());
    }
}
