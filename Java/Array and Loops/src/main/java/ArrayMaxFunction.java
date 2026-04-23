public class ArrayMaxFunction {

    // Function to find max value
    static int getMax(int[] arr) {

        int max = arr[0]; // প্রথম element কে max ধরা

        // Loop দিয়ে compare করা
        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > max) {
                max = arr[i]; // বড় হলে update
            }
        }

        return max; // max return
    }

    public static void main(String[] args) {

        int[] arr = {10, 50, 30, 20};

        int maxValue = getMax(arr); // function call

        System.out.println("Max = " + maxValue);
    }
}
