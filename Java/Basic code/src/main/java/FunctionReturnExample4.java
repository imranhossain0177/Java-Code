public class FunctionReturnExample4 {

    // Function: returns factorial of n
    static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i; // multiply i
        }
        return fact; // return result
    }

    public static void main(String[] args) {
        int num = 5;
        int result = factorial(num); // call function
        System.out.println(num + "! = " + result);
    }
}
