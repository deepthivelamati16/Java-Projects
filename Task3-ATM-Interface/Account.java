import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a bank account. Fields are private to demonstrate encapsulation.
 */
public class Account {
    private final String userId;
    private final String pin;
    private final String accountHolderName;
    private double balance;
    private final ArrayList<Transaction> transactions;

    public Account(String userId, String pin, String accountHolderName, double openingBalance) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be empty.");
        }
        if (pin == null || pin.trim().isEmpty()) {
            throw new IllegalArgumentException("PIN cannot be empty.");
        }
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }

        this.userId = userId;
        this.pin = pin;
        this.accountHolderName = accountHolderName;
        this.balance = openingBalance;
        this.transactions = new ArrayList<>();
    }

    public String getUserId() {
        return userId;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public boolean checkPin(String enteredPin) {
        return pin.equals(enteredPin);
    }

    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    public boolean deposit(double amount) {
        if (amount <= 0 || !Double.isFinite(amount)) {
            return false;
        }
        balance += amount;
        transactions.add(new Transaction("Deposit", amount, "Cash deposit"));
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || !Double.isFinite(amount)) {
            return false;
        }
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        transactions.add(new Transaction("Withdrawal", amount, "Cash withdrawal"));
        return true;
    }

    /**
     * Records the outgoing side of a transfer after the ATM has validated it.
     */
    public void recordOutgoingTransfer(double amount, String recipientId) {
        balance -= amount;
        transactions.add(new Transaction("Transfer sent", amount, "To account " + recipientId));
    }

    /**
     * Records the incoming side of a transfer.
     */
    public void recordIncomingTransfer(double amount, String senderId) {
        balance += amount;
        transactions.add(new Transaction("Transfer received", amount, "From account " + senderId));
    }

    public void showTransactionHistory() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions recorded in this session.");
            return;
        }

        System.out.println("\n---------------- TRANSACTION HISTORY ----------------");
        System.out.printf("%-4s %-22s %-14s %-22s %-20s%n",
                "No.", "Type", "Amount (Rs.)", "Details", "Date & Time");
        System.out.println("------------------------------------------------------------------------------------------");

        for (int i = 0; i < transactions.size(); i++) {
            Transaction transaction = transactions.get(i);
            System.out.printf("%-4d %-22s %-14.2f %-22s %-20s%n",
                    i + 1,
                    transaction.getType(),
                    transaction.getAmount(),
                    transaction.getDetails(),
                    transaction.getFormattedDateTime());
        }
        System.out.println("------------------------------------------------------------------------------------------");
    }
}
