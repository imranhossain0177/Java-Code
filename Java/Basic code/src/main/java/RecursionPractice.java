import java.util.Scanner;

public class RecursionPractice {

    // 1️⃣ Factorial using recursion
    static int factorial(int n) {
        if (n == 0 || n == 1) { // base case
            return 1;
        }
        return n * factorial(n - 1); // recursive call
    }

    // 2️⃣ Sum from 1 to n using recursion
    static int sum(int n) {
        if (n == 0) return 0; // base case
        return n + sum(n - 1); // recursive call
    }

    // 3️⃣ Reverse a number using recursion
    static int reverse(int n, int rev) {
        if (n == 0) return rev; // base case
        return reverse(n / 10, rev * 10 + n % 10); // recursive call
    }

    // 4️⃣ Fibonacci nth number using recursion
    static int fibonacci(int n) {
        if (n == 0) return 0; // base case
        if (n == 1) return 1; // base case
        return fibonacci(n - 1) + fibonacci(n - 2); // recursive call
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Factorial
        System.out.print("Enter number for factorial: ");
        int num1 = sc.nextInt();
        System.out.println(num1 + "! = " + factorial(num1));

        // Sum
        System.out.print("Enter number for sum 1 to n: ");
        int num2 = sc.nextInt();
        System.out.println("Sum 1 to " + num2 + " = " + sum(num2));

        // Reverse
        System.out.print("Enter number to reverse: ");
        int num3 = sc.nextInt();
        System.out.println("Reversed = " + reverse(num3, 0));

        // Fibonacci
        System.out.print("Enter number of Fibonacci terms: ");
        int n = sc.nextInt();
        System.out.print("Fibonacci series: ");
        for (int i = 0; i < n; i++) {
            System.out.print(fibonacci(i) + " ");
        }
        System.out.println();
    }
}
