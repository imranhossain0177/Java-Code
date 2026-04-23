import java.util.Random;

public class RandomPasswordGenerator {

    public static void main(String[] args) {

        // Generate random password of length 8
        String password = generateRandomPassword(8);

        // Print the generated password
        System.out.println("Random Password: " + password);
    }

    // Function to generate random password
    public static String generateRandomPassword(int len) {

        // 1. Characters pool → numbers + uppercase + lowercase + special characters
        String chars = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ"
                + "abcdefghijklmnopqrstuvwxyz"
                + "!@#$%&";

        // 2. Random object to generate random numbers
        Random rnd = new Random();

        // 3. StringBuilder to build password efficiently
        StringBuilder sb = new StringBuilder(len);

        // 4. Loop to add 'len' random characters
        for (int i = 0; i < len; i++) {
            // pick a random index from chars string and append to sb
            sb.append(chars.charAt(rnd.nextInt(chars.length())));
        }

        // 5. Convert StringBuilder to String and return
        return sb.toString();
    }
}