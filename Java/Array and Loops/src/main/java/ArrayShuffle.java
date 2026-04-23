import java.util.Random;

public class ArrayShuffle {

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        Random random = new Random();

        // Shuffle logic
        for (int i = 0; i < arr.length; i++) {

            int randomIndex = random.nextInt(arr.length);

            // Swap
            int temp = arr[i];
            arr[i] = arr[randomIndex];
            arr[randomIndex] = temp;
        }

        // Print shuffled array
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
