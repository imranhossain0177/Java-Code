public class ArrayDuplicate {

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 20, 10};

        // Nested loop to compare
        for (int i = 0; i < arr.length; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] == arr[j]) {

                    // Duplicate found
                    System.out.println("Duplicate: " + arr[i]);
                }
            }
        }
    }
}
