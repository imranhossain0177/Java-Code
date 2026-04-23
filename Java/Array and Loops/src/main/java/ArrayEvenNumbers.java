public class ArrayEvenNumbers {
    public static void main(String[] args) {

        int[] arr = {10, 15, 20, 25, 30};

        // Loop through array
        for (int i = 0; i < arr.length; i++)
        {

            // Check if number is even
            if (arr[i] % 2 == 0) {

                // Print even number
                System.out.println(arr[i]);
            }
        }
    }


}
