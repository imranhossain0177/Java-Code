import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateDifferenceExample {

    // Function to calculate difference between a past date and now
    public void dateDifference() throws ParseException {

        // 1. Define a past date as String
        String thatDay = "15/08/2020 01:15:47 PM";

        // 2. Create SimpleDateFormat object matching the date string format
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss aa");

        // 3. Convert the string into Date object
        Date date1 = formatter.parse(thatDay);

        // 4. Get current date & time
        Date date2 = new Date();

        // 5. Difference in milliseconds
        long diffMillis = date2.getTime() - date1.getTime();

        // 6. Convert milliseconds into years, days, hours, minutes, seconds
        long year = diffMillis / (1000L * 60 * 60 * 24 * 365);        // total years
        long day = (diffMillis / (1000 * 60 * 60 * 24)) % 365;       // remaining days
        long hour = (diffMillis / (1000 * 60 * 60)) % 24;            // remaining hours
        long minutes = (diffMillis / (1000 * 60)) % 60;              // remaining minutes
        long second = (diffMillis / 1000) % 60;                      // remaining seconds

        // 7. Print the result
        System.out.println("Year(s): " + year);
        System.out.println("Day(s): " + day);
        System.out.println("Hour(s): " + hour);
        System.out.println("Minute(s): " + minutes);
        System.out.println("Second(s): " + second);
    }

    // Main method to run
    public static void main(String[] args) throws ParseException {
        DateDifferenceExample example = new DateDifferenceExample();
        example.dateDifference();
    }
}