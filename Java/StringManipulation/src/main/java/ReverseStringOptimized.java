public class ReverseStringOptimized {
    // Function to reverse a given string using StringBuilder
    public static String reverseString(String str) {

        // 1. Create StringBuilder object with the original string
        // StringBuilder → mutable, efficient for modifying strings
        StringBuilder sb = new StringBuilder(str);

        // 2. Use built-in reverse() method
        sb.reverse(); // reverses the string in place

        // 3. Convert StringBuilder back to String
        return sb.toString();
    }

    public static void main(String[] args) {

        String original = "Bangladesh";

        // Call the function to reverse
        String reversed = reverseString(original);

        // Print results
        System.out.println("Original: " + original);
        System.out.println("Reversed: " + reversed);
    }
}
