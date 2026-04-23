import java.util.LinkedHashSet;

public class DuplicateCharacters {

    public static void main(String[] args) {

        // Original String
        String myStr = "programming";

        // Convert string to char array
        char[] chars = myStr.toCharArray();

        // LinkedHashSet to store unique characters
        // LinkedHashSet preserves the insertion order
        LinkedHashSet<Character> hashSet = new LinkedHashSet<>();

        // LinkedHashSet to store duplicate characters
        LinkedHashSet<Character> newHashSet = new LinkedHashSet<>();

        // Loop through each character
        for (char c : chars) {

            // Try to add to hashSet
            // add() returns false if element already exists
            if (!hashSet.add(c)) {
                // If character already exists → duplicate → add to newHashSet
                newHashSet.add(c);
            }

            // Add character to hashSet (redundant here, already handled by add() check)
            hashSet.add(c);
        }

        // Print duplicate characters
        System.out.println("Duplicate characters: " + newHashSet);
    }
}