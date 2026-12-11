import java.util.Scanner;

/**
 * Entry point for the ATM Interface project.
 */
public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();

        // Sample accounts for demonstration and testing.
        bank.addAccount(new Account("user101", "1234", "Abhinaya", 10000.00));
        bank.addAccount(new Account("user102", "5678", "Rahul", 5000.00));

        try (Scanner scanner = new Scanner(System.in)) {
            ATM atm = new ATM(bank, scanner);
            atm.start();
        }
    }
}
