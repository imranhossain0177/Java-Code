import java.util.Arrays; // Arrays class import (sort করার জন্য)

public class ArraySortExample { // Class name

    // Method / Function
    // return type = void (কিছু return করবে না)
    public void arraySort() {

        // Array declare এবং initialize
        int[] numbers = {100, 80, 99, 56, 62, 24, 39, 40, 17};

        // Arrays.sort() দিয়ে array ascending order এ sort করা
        Arrays.sort(numbers);

        // Loop দিয়ে sorted array print করা
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]); // প্রতিটা element print
        }
    }

    // Main method (program run এখান থেকে হয়)
    public static void main(String[] args) {

        // Class এর object তৈরি
        ArraySortExample obj = new ArraySortExample();

        // Method call
        obj.arraySort();
    }
}
