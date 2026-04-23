public class SplitExample {
    public static void main(String[] args) {

        // Original String
        String s1 = "I love Java programming";

        // USE: String কে parts এ ভাগ করা
        // "\\s" → space দিয়ে split করবে
        // return type → String array
        String[] words = s1.split("\\s"); // words array: ["I", "love", "Java", "programming"]

        // print each word
        for (int i = 0; i < words.length; i++) {
            System.out.println("Word " + i + ": " + words[i]);
        }
    }

}
