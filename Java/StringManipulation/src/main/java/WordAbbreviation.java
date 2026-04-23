import java.util.Scanner;

public class WordAbbreviation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Take input from user
        System.out.print("Enter a word: ");
        String word = sc.nextLine();

        // 2. Convert to uppercase for first and last letters
        char first = Character.toUpperCase(word.charAt(0));
        char last = Character.toUpperCase(word.charAt(word.length() - 1));

        // 3. Count of middle characters
        int middleCount = word.length() - 2; // exclude first and last

        // 4. Build final output
        String output = first + String.valueOf(middleCount) + last;

        // 5. Print the result
        System.out.println("Output: " + output);
    }
}