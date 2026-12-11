import java.util.HashMap;
import java.util.Map;

/**
 * Maintains the accounts available in this ATM simulation.
 */
public class Bank {
    private final Map<String, Account> accounts = new HashMap<>();

    public void addAccount(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null.");
        }
        if (accounts.containsKey(account.getUserId())) {
            throw new IllegalArgumentException("Duplicate User ID: " + account.getUserId());
        }
        accounts.put(account.getUserId(), account);
    }

    public Account findAccount(String userId) {
        return accounts.get(userId);
    }
}
