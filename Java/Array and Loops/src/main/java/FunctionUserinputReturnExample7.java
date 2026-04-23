import java.util.Scanner; // Scanner import করা, user input নেওয়ার জন্য

public class FunctionUserinputReturnExample7 {

    // Function: reverse a number and return it
    static int reverse(int n) {
        int rev = 0;               // reversed number রাখার variable
        while (n != 0) {           // যতক্ষণ number != 0
            rev = rev * 10 + n % 10; // last digit যোগ করে reverse বানানো
            n = n / 10;              // last digit remove করা
        }
        return rev;                 // reversed number return
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Scanner object

        System.out.print("Enter a number: ");
        int num = sc.nextInt();               // user থেকে number input

        int revNum = reverse(num);            // function call
        System.out.println("Reversed = " + revNum); // print reversed number
    }
}
