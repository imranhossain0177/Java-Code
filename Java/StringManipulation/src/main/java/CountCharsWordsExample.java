public class CountCharsWordsExample {
    public static void main(String[] args) {

        // Original String
        String mystr = "This is my    country";

        // -------------------------------
        // 1. Count total characters
        // -------------------------------
        // text.length() → space সহ সব character count করে
        System.out.println("Total characters = " + mystr.length());

        // -------------------------------
        // 2. Count total words
        // -------------------------------
        // split("\\s+") → এক বা একাধিক space অনুযায়ী words split করে
        String[] words = mystr.split("\\s+");

        // print total words
        System.out.println("Total words = " + words.length);
    }

}
