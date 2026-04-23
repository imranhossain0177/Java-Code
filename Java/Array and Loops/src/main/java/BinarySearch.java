import java.util.Scanner;
// Scanner class import করা হয়েছে user থেকে input নেওয়ার জন্য
//Index:  0   1   2   3   4   5
//Value: 10  20  30  40  50  60
public class BinarySearch {
// BinarySearch নামে class তৈরি

    public static int binarySearch(int[] arr, int target) {
        // binarySearch নামে method
        // arr → sorted array
        // target → যে element খুঁজবো
        // return করবে index (না পেলে -1)

        int low = 0;
        // low হলো array এর প্রথম index (0)

        int high = arr.length - 1;
        // high হলো array এর শেষ index

        while (low <= high) {
            // যতক্ষণ search করার range valid থাকে

            int mid = low + (high - low) / 2;
            // middle index বের করা
            // (low + high) না লিখে এভাবে লেখা safe

            if (arr[mid] == target)
                // যদি middle element target এর সমান হয়
                return mid;
            // তাহলে target পাওয়া গেছে → index return

            if (arr[mid] < target)
                // যদি middle element target এর চেয়ে ছোট হয়
                low = mid + 1;
                // target ডান পাশে আছে
                // তাই low কে mid+1 করা

            else
                // না হলে (arr[mid] > target)
                high = mid - 1;
            // target বাম পাশে আছে
            // তাই high কে mid-1 করা
        }

        return -1;
        // loop শেষ হলেও element না পাওয়া গেলে -1 return
    }

    public static void main(String[] args) {
        // main method → program এখান থেকেই শুরু হয়

        Scanner sc = new Scanner(System.in);
        // Scanner object তৈরি

        int[] arr = {10, 20, 30, 40, 50, 60};
        // Sorted array
        // Binary Search কাজ করার জন্য array অবশ্যই sorted হতে হবে

        System.out.print("Enter number to search: ");
        // user কে input দিতে বলা

        int target = sc.nextInt();
        // user input নেওয়া (যে number খুঁজবো)

        int result = binarySearch(arr, target);
        // binarySearch function call
        // return value result এ রাখা

        if (result != -1)
            // যদি result -1 না হয়
            System.out.println("Element found at index: " + result);
            // তাহলে element পাওয়া গেছে → index print

        else
            // যদি result -1 হয়
            System.out.println("Element not found");
        // element array তে নেই
    }
}
