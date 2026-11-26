package Week6;

// This class represents a Bank Account and enforces strict business rules using encapsulation.
public class BankAccount {

    // Private fields
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    // Constructor
    public BankAccount(String accountNumber, String accountHolderName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;

        // Validate initial balance
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            this.balance = 0;
            System.out.println("Warning: Initial balance cannot be negative. Set to 0.");
        }
    }

    // ===== GETTERS (read-only for account number and holder) =====
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    // Note: there is NO setBalance() method.
    // The balance can ONLY change via deposit() and withdraw().

    // ===== BUSINESS LOGIC METHODS =====

    public void deposit(double amount) {
        // Validation: amount must be positive
        if (amount > 0) {
            balance += amount;
            System.out.printf("Deposited: KSh %.2f. New Balance: KSh %.2f%n", amount, balance);
        } else {
            System.out.println("Error: Deposit amount must be positive.");
        }
    }

    public void withdraw(double amount) {
        // Validation 1: amount must be positive
        if (amount <= 0) {
            System.out.println("Error: Withdrawal amount must be positive.");
            return; // Exit the method early
        }

        // Validation 2: sufficient funds
        if (amount > balance) {
            System.out.println("Error: Insufficient funds. Available balance: KSh " + balance);
            return;
        }

        // All validations passed
        balance -= amount;
        System.out.printf("Withdrew: KSh %.2f. New Balance: KSh %.2f%n", amount, balance);
    }
}
