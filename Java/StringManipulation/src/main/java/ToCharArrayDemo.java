public class ToCharArrayDemo {
    public static void main(String[] args) {

        // String declare
        String text = "Java";

        // USE: String কে char array এ convert করা
        char[] chars = text.toCharArray();

        // Loop দিয়ে প্রতিটা character print
        for (int i = 0; i < chars.length; i++) {
            System.out.println(chars[i]);
        }
    }

}
