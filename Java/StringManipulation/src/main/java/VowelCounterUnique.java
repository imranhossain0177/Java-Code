import java.util.HashSet;

public class VowelCounterUnique {

    public static void main(String[] args) {

        // Original String
        String myStr = "I am a SQA Engineer";

        // String containing lowercase vowels only
        String vowels = "aeiou";

        // Total vowels counter
        int count = 0;

        // HashSet to store unique vowels
        HashSet<Character> hashSet = new HashSet<>();

        // Convert string to lowercase and then to char array
        // lowercase → to handle both uppercase and lowercase letters
        char[] chars = myStr.toLowerCase().toCharArray();

        // Loop through each character
        for (char c : chars) {

            // Check if character is a vowel
            if (vowels.indexOf(c) != -1) {

                count++; // increment total vowels count

                hashSet.add(c); // add vowel to HashSet (unique only)
            }
        }

        // Print total vowels found
        System.out.println("Total vowels found = " + count);

        // Print total unique vowels found
        System.out.println("Total unique vowels found = " + hashSet.size());
    }
}