// Class name
public class ArraySumFunction {

    // Function to calculate sum of array
    // return type = int (কারণ sum একটা number)
    static int getSum(int[] arr) {

        int sum = 0; // sum রাখার variable

        // Loop দিয়ে সব element যোগ করা
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i]; // array এর element যোগ
        }

        return sum; // sum return করা
    }

    public static void main(String[] args) {

        // Array declare
        int[] numbers = {10, 20, 30};

        // Function call
        int result = getSum(numbers);

        // Print result
        System.out.println("Sum = " + result);
    }
}
