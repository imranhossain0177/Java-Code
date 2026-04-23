public class StringBuilderLoop {
    public static void main(String[] args) {

        String[] words = {"I", "love", "Java"};
        StringBuilder sb = new StringBuilder();

        // loop দিয়ে words যোগ করা
        for(String word : words){
            sb.append(word).append(" "); // each word + space
        }

        System.out.println(sb.toString()); // "I love Java "
    }
}
