public class DuplicateCountExample {

    public static void main(String[] args) {

        int[] numbers = {1, 2, 3, 1, 2, 4, 5, 6, 3, 3, 1, 4};

        for (int i = 0; i < numbers.length; i++) {

            int count = 1;
            boolean alreadyCounted = false; // আগেই count হয়েছে কিনা

            // আগের element গুলোর সাথে check
            for (int k = 0; k < i; k++) {
                if (numbers[i] == numbers[k]) {
                    alreadyCounted = true;
                    break;
                }
            }

            // যদি আগেই count করা হয়ে থাকে, skip
            if (alreadyCounted) {
                continue;
            }

            // সামনে থাকা element গুলোর সাথে compare
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] == numbers[j]) {
                    count++;
                }
            }

            if (count > 1) {
                System.out.println(numbers[i] + " appears " + count + " times");
            }
        }
    }
}
