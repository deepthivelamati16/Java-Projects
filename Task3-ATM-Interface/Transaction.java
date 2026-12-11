import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Stores one transaction performed during the current program session.
 */
public class Transaction {
    private final String type;
    private final double amount;
    private final String details;
    private final LocalDateTime dateTime;

    public Transaction(String type, double amount, String details) {
        this.type = type;
        this.amount = amount;
        this.details = details;
        this.dateTime = LocalDateTime.now();
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getDetails() {
        return details;
    }

    public String getFormattedDateTime() {
        return dateTime.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
    }
}
