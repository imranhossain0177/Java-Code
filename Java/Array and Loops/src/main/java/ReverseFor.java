import java.util.Scanner;

public class ReverseFor {

    // Function: reverse a number using for loop
    static int reverse(int n) {
        int rev = 0;
        for (; n != 0; ) {                  // loop variable হলো n
            rev = rev * 10 + n % 10;        // last digit যোগ করা
            n = n / 10;                     // last digit remove
        }
        return rev;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int revNum = reverse(num);
        System.out.println("Reversed = " + revNum);
    }
}
