public class ReplaceExample {
    public static void main(String[] args) {

        // Original String
        String text = "I love Java";

        // USE: simple replacement
        // "Java" কে "Python" দ্বারা replace করবে
        // replace() → exact match replace করে
        String newText = text.replace("Java", "Python");

        // print new String
        System.out.println("Original: " + text);
        System.out.println("After replace: " + newText);
    }
}
