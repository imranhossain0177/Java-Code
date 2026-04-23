import java.util.HashMap;

public class CharFrequency {

    public static void main(String[] args) {

        // Original String
        String myStr = "programming";

        // Convert string to char array
        char[] chars = myStr.toCharArray();

        // Create HashMap to store character frequencies
        // Key → character, Value → number of occurrences
        HashMap<Character, Integer> hashMap = new HashMap<>();

        // Loop through each character
        for (char c : chars) {

            // getOrDefault(c, 0) → যদি character আগে থেকে map এ না থাকে, value=0
            // +1 → increment frequency
            hashMap.put(c, hashMap.getOrDefault(c, 0) + 1);
        }

        // Print character frequencies
        System.out.println("Character frequencies: " + hashMap);
    }
}