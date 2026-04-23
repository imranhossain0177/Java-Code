import java.util.Date;
import java.text.SimpleDateFormat;

public class DateExample {

    // Function to get today's date
    public void getTodate() {

        // 1. Create a Date object with current date & time
        Date date = new Date();
        System.out.println("Current Date & Time: " + date);

        // 2. Get timestamp (milliseconds since Jan 1, 1970)
        long timestamp = date.getTime();
        System.out.println("Timestamp (milliseconds since epoch): " + timestamp);

        // 3. Format the date in a readable format
        // dd → day
        // MM → month
        // yyyy → year
        // hh → hour (12-hour format)
        // mm → minutes
        // ss → seconds
        // aa → AM/PM
        SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy hh:mm:ss aa");

        // Format using timestamp (you can also format using date object directly)
        String todaysDate = formatter.format(timestamp);
        // Alternative: String todaysDate = formatter.format(date);

        System.out.println("Formatted Date & Time: " + todaysDate);
    }

    // Main method to run the function
    public static void main(String[] args) {
        DateExample example = new DateExample();
        example.getTodate();
    }
}