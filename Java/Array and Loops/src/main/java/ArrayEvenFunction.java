public class ArrayEvenFunction {

    // Function to print even numbers
    // return type = void (কিছু return করবো না)
    static void printEven(int[] arr) {

        // Loop through array
        for (int i = 0; i < arr.length; i++) {

            // Check even
            if (arr[i] % 2 == 0) {
                System.out.println(arr[i]); // print even number
            }
        }
    }

    public static void main(String[] args) {

        int[] arr = {10, 15, 20, 25, 30};

        printEven(arr); // function call
    }
}
