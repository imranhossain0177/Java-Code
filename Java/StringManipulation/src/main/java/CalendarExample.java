import java.util.Date;
import java.util.Calendar;
import java.text.ParseException;

public class CalendarExample {

    public static void main(String[] args) throws ParseException {

        // -------------------------------
        // 1. Get current date & time
        // -------------------------------
        Date date = new Date(); // current date & time
        System.out.println("Current Date: " + date);

        // -------------------------------
        // 2. Create a Calendar instance
        // -------------------------------
        Calendar calendar = Calendar.getInstance(); // create calendar object
        calendar.setTime(date); // set current date in calendar

        // -------------------------------
        // 3. Manipulate date
        // -------------------------------

        // Add 1 year to current date
        calendar.add(Calendar.YEAR, 1);
        // Subtract 1 day from current date
        calendar.add(Calendar.DATE, -1);
        // Add 3 months to current date
        calendar.add(Calendar.MONTH, 3);

        // -------------------------------
        // 4. Get updated date from calendar
        // -------------------------------
        Date updatedDate = calendar.getTime();
        System.out.println("Updated Date: " + updatedDate);
    }
}
// 1. Calendar.getInstance() → creates a Calendar object with current date & time
// 2. setTime(date) → set a specific Date object in Calendar
// 3. calendar.add(field, value) → add or subtract value to the field
//    - Calendar.YEAR → year
//    - Calendar.MONTH → month
//    - Calendar.DATE → day
//    - value can be negative → subtract
// 4. getTime() → returns updated Date object from Calendar
// 5. Useful when you need to calculate future or past dates easily