public class FunctionReturnExample1 {

    // Function: returns sum of two numbers
    static int add(int a, int b) {
        int sum = a + b; // sum calculate
        return sum;      // return value to caller
    }

    public static void main(String[] args) {

        int result = add(5, 7); // call function and store return
        System.out.println("Sum = " + result); // print returned value
    }
}
