import java.util.Scanner;

public class ReverseWhile {

    // Function: reverse a number using while loop
    static int reverse(int n) {
        int rev = 0;                  // reversed number
        while (n != 0) {              // যতক্ষণ number != 0
            rev = rev * 10 + n % 10;  // last digit যোগ করে reverse
            n = n / 10;               // last digit remove
        }
        return rev;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();              // user input

        int revNum = reverse(num);           // function call
        System.out.println("Reversed = " + revNum);
    }
}
