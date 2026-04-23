public class VowelCounter {

    // Function to count vowels in a given string
    public int countVowels(String str) {

        // 1. Initialize count to 0
        int count = 0;

        // 2. String containing all vowels (lowercase + uppercase)
        String vowels = "aeiouAEIOU";

        // 3. Convert string to char array and loop through each character
        for (char ch : str.toCharArray()) {

            // 4. Check if current character exists in vowels string
            // indexOf(ch) != -1 → means character is a vowel
            if (vowels.indexOf(ch) != -1) {
                count++; // increase count for each vowel found
            }
        }

        // 5. Return total number of vowels
        return count;
    }

    public static void main(String[] args) {

        VowelCounter vc = new VowelCounter();

        String text = "Hello World!";

        int totalVowels = vc.countVowels(text);

        System.out.println("Total vowels in '" + text + "' = " + totalVowels);
    }
}