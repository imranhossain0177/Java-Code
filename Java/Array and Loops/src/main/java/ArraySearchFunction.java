public class ArraySearchFunction {

    // Function to search element
    static boolean isFound(int[] arr, int target) {

        // Loop দিয়ে search
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == target) {
                return true; // পেলে true return
            }
        }

        return false; // না পেলে false
    }

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40};

        boolean result = isFound(arr, 30);

        if (result)
            System.out.println("Element Found");
        else
            System.out.println("Element Not Found");
    }
}
