import java.util.Scanner;

public class FactorialRecursion {

    // Function: factorial using recursion
    static int factorial(int n) {
        if (n == 0 || n == 1) { // base case: 0! = 1, 1! = 1
            return 1;
        }
        return n * factorial(n - 1); // recursive call
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int result = factorial(num); // call recursive function
        System.out.println("Factorial = " + result);
    }
}
