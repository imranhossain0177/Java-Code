public class ReverseStringExample {
    // Function to reverse a given string
    public static String reverseString(String str) {

        // 1. Convert string to char array
        // toCharArray() → string কে character array এ convert করে
        char ch[] = str.toCharArray();

        // 2. Empty string for reversed result
        String rev = "";

        // 3. Loop from last character to first
        for (int i = ch.length - 1; i >= 0; i--) {
            // Add each character to rev
            rev += ch[i]; // rev = rev + ch[i]
        }

        // 4. Return reversed string
        return rev;
    }

    public static void main(String[] args) {

        String original = "Bangladesh";

        // Call function to reverse
        String reversed = reverseString(original);

        // Print result
        System.out.println("Original: " + original);
        System.out.println("Reversed: " + reversed);
    }
}
