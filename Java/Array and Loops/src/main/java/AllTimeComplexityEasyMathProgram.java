
import java.util.Scanner;

public class AllTimeComplexityEasyMathProgram {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ===================== Factorial =====================
        System.out.print("Enter number for factorial: ");
        int numFact = sc.nextInt(); // User থেকে number input নেওয়া

        int fact = 1; // factorial starts from 1
        for (int i = 1; i <= numFact; i++) { // Loop 1 থেকে n পর্যন্ত
            fact *= i; // i দিয়ে multiply করা
        }
        System.out.println(numFact + "! = " + fact); // Output
        System.out.println("Time Complexity (Factorial) = O(n) → loop runs n times");
        // Space Complexity = O(1) → constant memory ব্যবহার হচ্ছে
        System.out.println();

        // ===================== Fibonacci =====================
        System.out.print("Enter number of Fibonacci terms: ");
        int n = sc.nextInt(); // User থেকে number of terms input

        int a = 0, b = 1; // প্রথম দুইটি Fibonacci number
        System.out.print("Fibonacci series: ");
        for (int i = 0; i < n; i++) { // Loop n times
            System.out.print(a + " ");     // বর্তমান term print
            int c = a + b;                 // পরের term = previous two sum
            a = b;                         // shift previous values
            b = c;
        }
        System.out.println();
        System.out.println("Time Complexity (Fibonacci) = O(n) → loop runs n times");
        // Space Complexity = O(1) → constant memory ব্যবহার হচ্ছে
        System.out.println();

        // ===================== Reverse Number =====================
        System.out.print("Enter number to reverse: ");
        int numRev = sc.nextInt(); // User থেকে number input

        int rev = 0; // Reversed number store করার variable
        while (numRev != 0) { // যতক্ষণ number != 0
            rev = rev * 10 + numRev % 10; // last digit add করা
            numRev = numRev / 10;         // last digit remove করা
        }
        System.out.println("Reversed Number = " + rev); // Output
        System.out.println("Time Complexity (Reverse Number) = O(d) → d = number of digits");
        // Space Complexity = O(1) → constant memory ব্যবহার হচ্ছে
        System.out.println();

        // ===================== Sum of 1 to n =====================
        System.out.print("Enter number for sum 1 to n: ");
        int numSum = sc.nextInt();

        int sum = 0; // sum store করার variable
        for (int i = 1; i <= numSum; i++) { // Loop 1 থেকে n পর্যন্ত
            sum += i; // add i
        }
        System.out.println("Sum 1 to " + numSum + " = " + sum); // Output
        System.out.println("Time Complexity (Sum) = O(n) → loop runs n times");
        // Space Complexity = O(1)
        System.out.println();

        // ===================== Sum of Even Numbers =====================
        System.out.print("Enter number to sum even numbers up to: ");
        int numEven = sc.nextInt();

        int sumEven = 0; // sum of even numbers
        for (int i = 2; i <= numEven; i += 2) { // Only even numbers (increment by 2)
            sumEven += i;
        }
        System.out.println("Sum of even numbers 1 to " + numEven + " = " + sumEven);
        System.out.println("Time Complexity (Sum of Even) = O(n/2) ≈ O(n)");
        // Space Complexity = O(1)
        System.out.println();

        // ===================== Prime Numbers 2 to n =====================
        System.out.print("Enter number to print primes up to: ");
        int numPrime = sc.nextInt();

        System.out.print("Prime numbers: ");
        for (int i = 2; i <= numPrime; i++) { // check each number
            boolean isPrime = true;
            for (int j = 2; j <= i / 2; j++) { // check divisibility
                if (i % j == 0) {
                    isPrime = false;
                    break; // not prime
                }
            }
            if (isPrime) System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("Time Complexity (Prime numbers) = O(n * sqrt(n)) simple approach");
        // Space Complexity = O(1)
    }
}
//Key Points
//
//Factorial: O(n) → multiply 1..n
//
//Fibonacci (loop): O(n) → n terms calculate
//
//Reverse number: O(d) → d = number of digits
//
//Sum 1..n: O(n) → loop 1..n
//
//Sum of even numbers: O(n/2) ≈ O(n)
//
//Prime numbers 2..n: O(n * sqrt(n)) simple check
//
//সব example loops দিয়ে করা → beginner-friendly, memory safe
//
//সব জায়গায় Time Complexity comment আছে