import java.time.LocalDate;

public class DateManipulation {
    public static void main(String[] args) {

        LocalDate today = LocalDate.now();
        System.out.println("Today: " + today);

        // Add 2 years
        LocalDate plusYears = today.plusYears(2);
        System.out.println("2 years later: " + plusYears);

        // Subtract 3 months
        LocalDate minusMonths = today.minusMonths(3);
        System.out.println("3 months earlier: " + minusMonths);

        // Add 10 days
        LocalDate plusDays = today.plusDays(10);
        System.out.println("10 days later: " + plusDays);

        // Subtract 5 days
        LocalDate minusDays = today.minusDays(5);
        System.out.println("5 days earlier: " + minusDays);
    }
}
// 1. LocalDate → only date (YYYY-MM-DD)
// 2. LocalTime → only time (HH:mm:ss.nnn)
// 3. LocalDateTime → date + time together
// 4. DateTimeFormatter → format / parse string date-time
// 5. Instant → timestamp (UTC)
// 6. Duration / ChronoUnit → calculate difference
// 7. plusYears(), plusMonths(), plusDays() → add time
// 8. minusYears(), minusMonths(), minusDays() → subtract time
// 9. Always prefer java.time (Java 8+) instead of old Date/Calendar classes