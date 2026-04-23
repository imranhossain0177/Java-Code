import java.util.Random;   // Random class import
import java.util.Arrays;  // Arrays.toString() এর জন্য

public class ArrayShuffleExample { // Class name

    public static void main(String[] args) {

        // Original array
        int[] numbers = {50, 80, 92, 15, 61, 10, 78, 28, 44};

        // Random object তৈরি
        Random random = new Random();

        // Loop দিয়ে array shuffle করা
        for (int i = 0; i < numbers.length; i++) {

            // 0 থেকে array length পর্যন্ত random index তৈরি
            int index = random.nextInt(numbers.length);

            // Swap করার জন্য temporary variable
            int temp = numbers[index];

            // Swap logic
            numbers[index] = numbers[i];
            numbers[i] = temp;
        }

        // Shuffled array print
        System.out.println(Arrays.toString(numbers));
    }
}
