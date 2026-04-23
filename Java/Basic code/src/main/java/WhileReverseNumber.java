import java.util.Scanner;

public class WhileReverseNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); // input নেওয়ার জন্য

        System.out.print("Enter a number: ");
        int number = sc.nextInt(); // user input

        int reverse = 0; // reverse number রাখার variable

        // যতক্ষণ number 0 না হয়
        while (number != 0) {

            int digit = number % 10;        // শেষ digit বের করা
            reverse = reverse * 10 + digit; // reverse বানানো
            number = number / 10;            // শেষ digit বাদ দেওয়া
        }

        System.out.println("Reversed Number: " + reverse);
    }
}
