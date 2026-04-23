public class ArrayMaxMin {
    public static void main(String[] args) {

        int[] arr = {25, 10, 45, 5, 30};

        // প্রথম element কে ধরে নিচ্ছি max ও min
        int max = arr[0];
        int min = arr[0];

        // Loop দিয়ে compare
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i]; // নতুন max
            }
            if (arr[i] < min) {
                min = arr[i]; // নতুন min
            }
        }

        System.out.println("Maximum = " + max);
        System.out.println("Minimum = " + min);

        // Time Complexity: O(n)
    }
}
