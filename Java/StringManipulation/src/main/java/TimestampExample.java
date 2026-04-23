import java.time.Instant;

public class TimestampExample {
    public static void main(String[] args) {

        // Current timestamp (UTC)
        Instant timestamp = Instant.now();
        System.out.println("Current timestamp: " + timestamp);

        // Convert to epoch milliseconds
        long epochMilli = timestamp.toEpochMilli();
        System.out.println("Epoch milliseconds: " + epochMilli);

        // Convert to epoch seconds
        long epochSec = timestamp.getEpochSecond();
        System.out.println("Epoch seconds: " + epochSec);
    }
}