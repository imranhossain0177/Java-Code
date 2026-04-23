import java.util.ArrayList; // ArrayList class import

public class ArrayListToArrayExample { // Class name

    public static void main(String[] args) {

        // String টাইপের ArrayList তৈরি
        ArrayList<String> fruits = new ArrayList<String>();

        // ArrayList এ data add করা
        fruits.add("Mango");
        fruits.add("Banana");
        fruits.add("Litchi");
        fruits.add("Jackfruit");
        fruits.add("Guava");

        // index 1 এর element print করা
        // index 0 = Mango, index 1 = Banana
        System.out.println(fruits.get(1)); // Output: Banana

        // ArrayList কে Array তে convert করা
        // new String[0] মানে Java নিজে size ঠিক করে নেবে
        String[] arr = fruits.toArray(new String[0]);

        // Array এর length print
        System.out.println(arr.length); // total element count

        // Array এর প্রথম element print
        System.out.println(arr[0]); // Mango
    }
}
