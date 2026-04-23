import java.util.LinkedHashSet;

public class ConvertHashSetToString {

    public static void main(String[] args) {

        // Example: duplicate and all characters
        LinkedHashSet<Character> newHashSet = new LinkedHashSet<>();
        LinkedHashSet<Character> hashSet = new LinkedHashSet<>();

        // Suppose we already found duplicates and all chars
        // For demonstration, manually adding chars
        newHashSet.add('r');
        newHashSet.add('g');
        newHashSet.add('m');

        hashSet.add('p');
        hashSet.add('r');
        hashSet.add('o');
        hashSet.add('g');
        hashSet.add('a');
        hashSet.add('m');
        hashSet.add('i');
        hashSet.add('n');

        // -----------------------------
        // 1. Convert newHashSet (duplicates) to string
        // -----------------------------
        StringBuilder sb1 = new StringBuilder();
        for (char c : newHashSet) {
            sb1.append(c); // append each char to StringBuilder
        }

        // -----------------------------
        // 2. Convert hashSet (all chars) to string
        // -----------------------------
        StringBuilder sb2 = new StringBuilder();
        for (char c : hashSet) {
            sb2.append(c); // append each char to StringBuilder
        }

        // 3. Print results
        System.out.println("Duplicate characters as string: " + sb1);
        System.out.println("All characters as string: " + sb2);
    }
}