import java.util.Scanner;

public class PrintNumbersRecursion {

    // Function: print numbers from 1 to n
    static void printNumbers(int n) {
        if (n == 0) return; // base case

        printNumbers(n - 1); // recursion
        System.out.print(n + " "); // print after recursive call
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        printNumbers(n); // call recursive function
        System.out.println();
    }
}
