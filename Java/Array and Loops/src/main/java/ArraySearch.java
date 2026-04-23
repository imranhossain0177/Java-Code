public class ArraySearch {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};
        int key = 30; // যে element খুঁজবো

        boolean found = false; // element পাওয়া গেছে কিনা

        // Loop দিয়ে search
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                System.out.println("Element found at index " + i);
                found = true;
                break; // পাওয়া গেলে loop বন্ধ
            }
        }

        if (!found) {
            System.out.println("Element not found");
        }

        // Time Complexity: O(n)
    }
}
