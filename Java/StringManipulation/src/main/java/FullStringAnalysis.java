import java.util.*;

public class FullStringAnalysis {

    public static void main(String[] args) {

        // 1. Input string
        String myStr = "Programming is fun";

        // 2. Convert to lowercase to handle case-insensitivity
        String strLower = myStr.toLowerCase();

        // 3. Convert string to char array
        char[] chars = strLower.toCharArray();

        // ---------------------------
        // 4. Count total vowels and consonants
        // ---------------------------
        String vowels = "aeiou";
        int totalVowels = 0;
        int totalConsonants = 0;

        for (char c : chars) {
            if (Character.isLetter(c)) { // only letters
                if (vowels.indexOf(c) != -1) {
                    totalVowels++;
                } else {
                    totalConsonants++;
                }
            }
        }

        System.out.println("Total vowels: " + totalVowels);
        System.out.println("Total consonants: " + totalConsonants);

        // ---------------------------
        // 5. Unique characters using LinkedHashSet
        // ---------------------------
        LinkedHashSet<Character> uniqueChars = new LinkedHashSet<>();
        LinkedHashSet<Character> duplicateChars = new LinkedHashSet<>();

        for (char c : chars) {
            if (!uniqueChars.add(c) && Character.isLetter(c)) {
                duplicateChars.add(c);
            }
        }

        System.out.println("Unique characters: " + uniqueChars);
        System.out.println("Duplicate characters: " + duplicateChars);

        // ---------------------------
        // 6. Character frequency using HashMap
        // ---------------------------
        HashMap<Character, Integer> freqMap = new HashMap<>();
        for (char c : chars) {
            if (Character.isLetter(c)) { // only letters
                freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
            }
        }
        System.out.println("Character frequencies: " + freqMap);

        // ---------------------------
        // 7. Convert unique and duplicate chars to String
        // ---------------------------
        StringBuilder uniqueStr = new StringBuilder();
        StringBuilder duplicateStr = new StringBuilder();

        for (char c : uniqueChars) {
            uniqueStr.append(c);
        }
        for (char c : duplicateChars) {
            duplicateStr.append(c);
        }

        System.out.println("Unique characters as string: " + uniqueStr);
        System.out.println("Duplicate characters as string: " + duplicateStr);
    }
}