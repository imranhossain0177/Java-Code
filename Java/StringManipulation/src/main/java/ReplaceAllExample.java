public class ReplaceAllExample {
    public static void main(String[] args) {

        // Original String
        String text = "Java123 is fun 456";

        // USE: regex দিয়ে replace করতে
        // সব digit remove করতে replaceAll ব্যবহার হয়
        String newText = text.replaceAll("[0-9]", ""); // [0-9] = 0 থেকে 9 digit

        // print new String
        System.out.println("Original: " + text);
        System.out.println("After replaceAll: " + newText);
    }
}
