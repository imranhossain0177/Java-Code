public class EqualsExample {
    public static void main(String[] args) {

        // Declare two strings
        String s1 = "Admin";
        String s2 = "Admin";

        // USE: check if s1 and s2 are exactly same
        // value based comparison
        boolean isEqual = s1.equals(s2);

        // print result
        System.out.println("Are s1 and s2 equal? " + isEqual);
    }
}
