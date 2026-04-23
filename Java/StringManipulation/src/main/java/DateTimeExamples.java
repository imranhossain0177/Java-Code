import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

public class DateTimeExamples {
    public static void main(String[] args) {

        // Get current date
        LocalDate today = LocalDate.now();
        System.out.println("Today's Date: " + today);

        // Get current time
        LocalTime nowTime = LocalTime.now();
        System.out.println("Current Time: " + nowTime);

        // Get current date and time
        LocalDateTime nowDateTime = LocalDateTime.now();
        System.out.println("Current Date & Time: " + nowDateTime);
    }
}