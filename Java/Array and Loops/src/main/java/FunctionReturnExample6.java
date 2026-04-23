public class FunctionReturnExample6 {

    // Function: reverse a number and return
    static int reverse(int n) {
        int rev = 0;
        while (n != 0) {
            rev = rev * 10 + n % 10;
            n = n / 10;
        }
        return rev;
    }

    public static void main(String[] args) {
        int num = 1234;
        int revNum = reverse(num); // call function
        System.out.println("Reversed = " + revNum);
    }
}
