public class CharAtExample {
    public static void main(String[] args) {

        // একটি String declare করা হলো
        String text = "Bangladesh";

        // charAt(index) ব্যবহার করে
        // নির্দিষ্ট index এর character নেওয়া হয়
        // index সবসময় 0 থেকে শুরু হয়
        char ch = text.charAt(0);  // index 0 → 'B'

        // character print করা
        System.out.println(ch);
    }
}
