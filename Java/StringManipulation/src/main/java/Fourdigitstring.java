public class Fourdigitstring {
    public static void main(String[] args) {

        // 1. Original message containing the secret code
        String message = "Your secret code is 1234. don’t share with anybody.\r\nBvwt3fpjs2S";

        // 2. Remove all non-digit characters using regex
        // [^0-9] → matches anything NOT a digit
        // replaceAll("[^0-9]", "") → keeps only digits
        String digitsOnly = message.replaceAll("[^0-9]", "");

        // 3. Take the first 4 digits as code
        String code = digitsOnly.substring(0, 4);

        // 4. Print the extracted code
        System.out.println("Your secret code is: " + code);
    }

}
