public class TrimExample {
    public static void main(String[] args) {

        // Original String with extra spaces
        String text = "   Hello World   ";

        // USE: String এর শুরু ও শেষের extra blank space remove করতে
        String trimmedText = text.trim();

        // print results
        System.out.println("Original: '" + text + "'");
        System.out.println("Trimmed: '" + trimmedText + "'");
    }
}
