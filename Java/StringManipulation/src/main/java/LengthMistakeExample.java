public class LengthMistakeExample {
    public static void main(String[] args) {

        String a = "";     // empty string (কিছু নাই)
        String b = null;   // null (String ই নাই)

        // empty string এর length = 0
        System.out.println(a.length());

        // নিচের line run করলে error হবে
        // কারণ null এর কোনো length নাই
        // System.out.println(b.length()); // NullPointerException
    }
}
