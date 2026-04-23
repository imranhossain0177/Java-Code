import java.util.Scanner;

public class WhileSumUntilMinusOne {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); // keyboard input নেওয়ার জন্য

        int sum = 0;      // সব নাম্বারের যোগফল রাখবে
        int number;       // user input রাখবে

        System.out.println("Enter numbers (press -1 to stop):");

        while (true) {    // infinite loop (break দিয়ে থামানো হবে)

            number = sc.nextInt(); // user থেকে নাম্বার নেওয়া

            if (number == -1) {    // যদি -1 দেয়
                break;             // loop বন্ধ
            }

            sum = sum + number;    // sum এ number যোগ
        }

        System.out.println("Total Sum = " + sum); // final result
    }
}
