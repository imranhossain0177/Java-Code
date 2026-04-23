import java.util.Scanner;

public class ReverseDoWhile {

    // Function: reverse a number using do-while loop
    static int reverse(int n) {
        int rev = 0;
        do {
            rev = rev * 10 + n % 10;  // last digit যোগ
            n = n / 10;               // last digit remove
        } while (n != 0);             // condition check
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
