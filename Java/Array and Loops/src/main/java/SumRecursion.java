import java.util.Scanner;

public class SumRecursion {

    // Function: sum from 1 to n using recursion
    static int sum(int n) {
        if (n == 0) { // base case
            return 0;
        }
        return n + sum(n - 1); // recursive call
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int total = sum(n); // call recursive function
        System.out.println("Sum = " + total);
    }
}
