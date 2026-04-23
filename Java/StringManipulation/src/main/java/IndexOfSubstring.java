public class IndexOfSubstring {
    public static void main(String[] args) {

        String text = "I love Java programming";

        // substring খোঁজার জন্য indexOf()
        int index = text.indexOf("Java");

        // যদি substring না পায় তাহলে -1 return করে
        System.out.println(index);
    }
}
