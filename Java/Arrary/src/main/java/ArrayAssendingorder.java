// Class name
public class ArrayAssendingorder {

    // Function to sort array in ascending order
    // return type = int[] (কারণ sorted array return করবো)
    static int[] sortAscending(int[] arr) {

        // Outer loop: array এর প্রতিটা element এর জন্য
        for (int i = 0; i < arr.length; i++) {

            // Inner loop: current element এর সাথে বাকি element compare
            for (int j = i + 1; j < arr.length; j++) {

                // যদি আগের element বড় হয়, swap করবো
                if (arr[i] > arr[j]) {

                    int temp = arr[i]; // temporary variable
                    arr[i] = arr[j];   // ছোট value সামনে আনা
                    arr[j] = temp;     // বড় value পেছনে পাঠানো
                }
            }
        }

        return arr; // sorted array return
    }

    public static void main(String[] args) {

        // Array declare
        int[] numbers = {40, 10, 30, 20};

        // Function call
        int[] sortedArray = sortAscending(numbers);

        // Sorted array print
        System.out.println("Ascending Order Array:");

        for (int i = 0; i < sortedArray.length; i++) {
            System.out.print(sortedArray[i] + " ");
        }
    }
}
