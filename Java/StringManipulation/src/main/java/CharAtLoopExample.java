public class CharAtLoopExample {

    public static void main(String[] args) {

        String text = "Java";

        // length() ব্যবহার করে loop চালানো
        for (int i = 0; i < text.length(); i++) {

            // প্রতিটা index এর character print
            System.out.println("Index " + i + " = " + text.charAt(i));
        }
    }

}
