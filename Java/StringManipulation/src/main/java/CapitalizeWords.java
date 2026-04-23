public class CapitalizeWords {
    public static void main(String[] args) {

        // Original String
        String myStr = "i live in dhaka";

        // Split the string into words using space
        String[] words = myStr.split(" ");

        // StringBuilder use করি final result save করার জন্য
        StringBuilder sb = new StringBuilder();

        // Loop through each word
        for (int i = 0; i < words.length; i++) {

            // 1. Get first character of the word
            // charAt(0) → first character
            // String.valueOf → char to String
            // toUpperCase() → capitalize first letter
            String firstLetter = String.valueOf(words[i].charAt(0)).toUpperCase();

            // 2. Get rest of the word (from index 1 to end)
            String otherLetter = words[i].substring(1);

            // 3. Combine first letter + rest of word
            String eachWord = firstLetter + otherLetter;

            // 4. Append to StringBuilder with a space
            sb.append(eachWord).append(" ");
        }

        // Convert StringBuilder to String and remove trailing space
        System.out.println(sb.toString().trim());
    }
}
