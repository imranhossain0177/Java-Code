import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class ValidationExample {

    public static void main(String[] args) {

        // -------------------------------
        // 1. Email validation example
        // -------------------------------
        String email = "example123@gmail.com";

        // Regex pattern for email
        // ^ → start of string
        // [A-Za-z0-9+_.-]+ → allowed characters before @
        // @ → must contain @
        // [A-Za-z0-9.-]+ → domain part
        // $ → end of string
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

        // Check email using Pattern & Matcher
        Pattern emailPattern = Pattern.compile(emailRegex);
        Matcher emailMatcher = emailPattern.matcher(email);

        System.out.println("Is email valid? " + emailMatcher.matches());

        // -------------------------------
        // 2. Password validation example
        // -------------------------------
        String password = "Abc@1234";

        boolean validPassword = isValid(password);

        System.out.println("Is password valid? " + validPassword);
    }

    // Function to validate password
    public static boolean isValid(String password) {

        // Regex for password validation
        // (?=.*[0-9]) → at least one digit
        // (?=.*[a-z]) → at least one lowercase letter
        // (?=.*[A-Z]) → at least one uppercase letter
        // (?=.*[@#$%^&+=]) → at least one special character
        // (?=\\S+$) → no whitespace allowed
        // .{8,20} → length between 8 and 20
        String regex = "^(?=.*[0-9])"
                + "(?=.*[a-z])(?=.*[A-Z])"
                + "(?=.*[@#$%^&+=])"
                + "(?=\\S+$).{8,20}$";

        // Compile regex
        Pattern p = Pattern.compile(regex);

        // Match password with regex
        Matcher m = p.matcher(password);

        // Return true if matches
        return m.matches();
    }
}