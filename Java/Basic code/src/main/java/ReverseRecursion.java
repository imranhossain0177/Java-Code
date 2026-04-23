import java.util.Scanner;

public class ReverseRecursion {

    // Function: reverse number using recursion
    static int reverse(int n, int rev) {
        if (n == 0) { // base case
            return rev;
        }
        return reverse(n / 10, rev * 10 + n % 10); // recursive call
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int reversed = reverse(num, 0); // call recursive function
        System.out.println("Reversed = " + reversed);
    }
}
