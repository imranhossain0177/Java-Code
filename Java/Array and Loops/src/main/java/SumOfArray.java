public class SumOfArray {

    public static void main(String[] args) {

        int[] arr = {10, 20, 30};

        int sum = 0; // Variable to store sum

        // Loop to add all elements
        for (int i = 0; i < arr.length; i++) {

            sum = sum + arr[i];
        }

        // Print sum
        System.out.println("Total Sum = " + sum);
    }
}
