import java.util.HashSet; // HashSet class import

public class RemoveDuplicateExample { // Class name

    public static void main(String[] args) {

        // Array declare (এখানে duplicate value আছে)
        int[] numbers = {8, 7, 8, 9, 9, 5, 0, 1};

        // Integer টাইপের HashSet তৈরি
        // HashSet duplicate allow করে না
        HashSet<Integer> hashSet = new HashSet<Integer>();

        // Enhanced for loop দিয়ে array traverse করা
        for (int c : numbers) {

            // Array এর প্রতিটা element HashSet এ add করা
            // Duplicate হলে HashSet নিজে থেকেই ignore করবে
            hashSet.add(c);
        }

        // HashSet print (duplicate remove হয়ে যাবে)
        System.out.println(hashSet);
    }
}
