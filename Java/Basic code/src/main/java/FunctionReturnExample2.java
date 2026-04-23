public class FunctionReturnExample2 {

    // Function: returns true if number is even
    static boolean isEven(int n) {
        return n % 2 == 0; // true if divisible by 2
    }

    public static void main(String[] args) {
        int num = 10;

        boolean result = isEven(num); // call function
        System.out.println(num + " is Even? " + result);
    }
}
