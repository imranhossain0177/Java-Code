import java.time.LocalDateTime;
import java.time.Duration;
import java.time.temporal.ChronoUnit;

public class DateTimeDifference {
    public static void main(String[] args) {

        LocalDateTime start = LocalDateTime.of(2026, 2, 23, 10, 0);
        LocalDateTime end = LocalDateTime.of(2026, 2, 23, 15, 30);

        // Using Duration
        Duration duration = Duration.between(start, end);
        System.out.println("Difference in hours: " + duration.toHours());
        System.out.println("Difference in minutes: " + duration.toMinutes());

        // Using ChronoUnit
        long hours = ChronoUnit.HOURS.between(start, end);
        long minutes = ChronoUnit.MINUTES.between(start, end);
        System.out.println("Hours difference (ChronoUnit): " + hours);
        System.out.println("Minutes difference (ChronoUnit): " + minutes);
    }
}