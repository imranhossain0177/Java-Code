public class ArraySum {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40};

        int sum = 0; // sum variable
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i]; // add each element
        }

        System.out.println("Sum = " + sum);

        // Time Complexity = O(n)
        // Space Complexity = O(1)
    }
}
