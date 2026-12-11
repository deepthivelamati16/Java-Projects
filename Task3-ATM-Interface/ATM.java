import java.util.Scanner;

/**
 * Handles ATM login and the menu-driven banking operations.
 */
public class ATM {
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    private final Bank bank;
    private final Scanner scanner;

    public ATM(Bank bank, Scanner scanner) {
        this.bank = bank;
        this.scanner = scanner;
    }

    public void start() {
        System.out.println("=================================");
        System.out.println("        WELCOME TO ATM");
        System.out.println("=================================");

        Account account = authenticate();
        if (account == null) {
            System.out.println("\nAccess denied. Please contact your bank.");
            return;
        }

        System.out.println("\nLogin successful!");
        System.out.println("Welcome, " + account.getAccountHolderName() + ".");
        showMenu(account);
    }

    private Account authenticate() {
        for (int attempt = 1; attempt <= MAX_LOGIN_ATTEMPTS; attempt++) {
            System.out.print("\nEnter User ID: ");
            String userId = scanner.nextLine().trim();

            System.out.print("Enter PIN: ");
            String pin = scanner.nextLine().trim();

            Account account = bank.findAccount(userId);
            if (account != null && account.checkPin(pin)) {
                return account;
            }

            System.out.println("Invalid User ID or PIN.");
            int remaining = MAX_LOGIN_ATTEMPTS - attempt;
            if (remaining > 0) {
                System.out.println("Attempts remaining: " + remaining);
            }
        }
        return null;
    }

    private void showMenu(Account account) {
        boolean running = true;

        while (running) {
            System.out.println("\n============== ATM MENU ==============");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");
            System.out.println("======================================");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    account.showTransactionHistory();
                    break;
                case "2":
                    performWithdrawal(account);
                    break;
                case "3":
                    performDeposit(account);
                    break;
                case "4":
                    performTransfer(account);
                    break;
                case "5":
                    System.out.println("\nThank you for using our ATM. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1 to 5.");
            }

            if (running) {
                System.out.printf("Available balance: Rs. %.2f%n", account.getBalance());
            }
        }
    }

    private void performWithdrawal(Account account) {
        double amount = readAmount("Enter withdrawal amount: ");
        if (amount <= 0) {
            System.out.println("Please enter a valid amount greater than zero.");
        } else if (amount > account.getBalance()) {
            System.out.println("Insufficient Funds");
        } else if (account.withdraw(amount)) {
            System.out.println("Withdrawal successful. Please collect your cash.");
        }
    }

    private void performDeposit(Account account) {
        double amount = readAmount("Enter deposit amount: ");
        if (amount <= 0) {
            System.out.println("Please enter a valid amount greater than zero.");
        } else if (account.deposit(amount)) {
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Deposit could not be completed.");
        }
    }

    private void performTransfer(Account sender) {
        System.out.print("Enter recipient account ID: ");
        String recipientId = scanner.nextLine().trim();

        Account recipient = bank.findAccount(recipientId);
        if (recipient == null) {
            System.out.println("Recipient account not found.");
            return;
        }
        if (recipient == sender) {
            System.out.println("You cannot transfer money to the same account.");
            return;
        }

        double amount = readAmount("Enter transfer amount: ");
        if (amount <= 0) {
            System.out.println("Please enter a valid amount greater than zero.");
            return;
        }
        if (amount > sender.getBalance()) {
            System.out.println("Insufficient Funds");
            return;
        }

        // Both accounts are updated only after all validation succeeds.
        sender.recordOutgoingTransfer(amount, recipient.getUserId());
        recipient.recordIncomingTransfer(amount, sender.getUserId());
        System.out.println("Transfer successful to account " + recipient.getUserId() + ".");
    }

    private double readAmount(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();

        try {
            double amount = Double.parseDouble(input);
            if (!Double.isFinite(amount)) {
                return -1;
            }
            return amount;
        } catch (NumberFormatException exception) {
            System.out.println("Invalid amount. Please enter numbers only.");
            return -1;
        }
    }
}
