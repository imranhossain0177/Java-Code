public class ContainsExample {
    public static void main(String[] args) {

        // Declare two strings
        String s1 = "I love Java";
        String s2 = "Java";

        // USE: check if s1 এর ভিতরে s2 আছে কিনা
        // returns true / false
        boolean result = s1.contains(s2);

        // print result
        System.out.println("Does s1 contain s2? " + result);
    }
}
