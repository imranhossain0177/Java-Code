public class ArraySearchElement {

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40};
        int target = 30;

        boolean found = false;

        // Search loop
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == target) {
                found = true;
                break;
            }
        }

        if (found)
            System.out.println("Element Found");
        else
            System.out.println("Element Not Found");
    }
}
