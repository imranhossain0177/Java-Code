import java.util.Arrays;

public class AnagramCheck {

    public static void main(String[] args) {

        // Two words to check
        String word1 = "race";
        String word2 = "care";

        // 1. Convert both strings to char arrays
        char[] chars1 = word1.toCharArray();
        char[] chars2 = word2.toCharArray();

        // 2. Sort both char arrays alphabetically
        Arrays.sort(chars1); // ['a', 'c', 'e', 'r']
        Arrays.sort(chars2); // ['a', 'c', 'e', 'r']

        // 3. Compare sorted arrays using Arrays.equals()
        if (Arrays.equals(chars1, chars2)) {
            System.out.println("Anagram");     // all letters match
        } else {
            System.out.println("Not anagram"); // letters do not match
        }
    }
}