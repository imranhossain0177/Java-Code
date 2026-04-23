import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class EmailPasswordValidator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String email;
        String password;

        // ---------------------------
        // Email Input and Validation
        // ---------------------------
        while (true) {
            System.out.print("Enter your email: ");
            email = sc.nextLine();

            if (isValidEmail(email)) {
                System.out.println("Email is valid ✅");
                break; // exit loop if valid
            } else {
                System.out.println("Invalid email ❌. Please try again.");
            }
        }

        // ---------------------------
        // Password Input and Validation
        // ---------------------------
        while (true) {
            System.out.print("Enter your password: ");
            password = sc.nextLine();

            if (isValidPassword(password)) {
                System.out.println("Password is valid ✅");
                break; // exit loop if valid
            } else {
                System.out.println("Invalid password ❌. Must be 8-20 chars, include uppercase, lowercase, digit & special char. Try again.");
            }
        }

        System.out.println("\nYour account is successfully created!");
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);
    }

    // ---------------------------
    // Function to validate Email
    // ---------------------------
    public static boolean isValidEmail(String email) {
        // Simple email regex pattern
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        Pattern p = Pattern.compile(regex);
        Matcher m = p.matcher(email);
        return m.matches();
    }

    // ---------------------------
    // Function to validate Password
    // ---------------------------
    public static boolean isValidPassword(String password) {
        // Password must have:
        // at least one digit, one lowercase, one uppercase,
        // one special character, no spaces, length 8-20
        String regex = "^(?=.*[0-9])"
                + "(?=.*[a-z])(?=.*[A-Z])"
                + "(?=.*[@#$%^&+=])"
                + "(?=\\S+$).{8,20}$";

        Pattern p = Pattern.compile(regex);
        Matcher m = p.matcher(password);
        return m.matches();
    }
}