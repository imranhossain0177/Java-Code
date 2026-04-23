import java.util.Arrays;

public class SortStringChars {

    public static void main(String[] args) {

        // Original String
        String myStr = "hello";

        // 1. Convert String to char array
        // toCharArray() → string কে individual character array এ convert করে
        char[] chars = myStr.toCharArray();

        // 2. Sort the char array alphabetically
        Arrays.sort(chars); // ['e', 'h', 'l', 'l', 'o']

        // 3. Convert char array to String using Arrays.toString()
        // note: Arrays.toString() returns a string like "[e, h, l, l, o]"
        String str = Arrays.toString(chars);
        System.out.println("Using Arrays.toString(): " + str);

        // 4. Convert char array to String using StringBuilder (better for clean string)
        StringBuilder sb = new StringBuilder();
        sb.append(chars); // append chars array → converts to "ehllo" (no commas/brackets)
        System.out.println("Using StringBuilder: " + sb);
    }
}