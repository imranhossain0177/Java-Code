import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ParseDateTime {
    public static void main(String[] args) {

        String dateStr = "2026-02-23 15:45";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        // Parse string to LocalDateTime
        LocalDateTime dateTime = LocalDateTime.parse(dateStr, formatter);

        System.out.println("Parsed DateTime: " + dateTime);
    }
}