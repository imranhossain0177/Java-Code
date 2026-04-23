public class SubstringExample {
    public static void main(String[] args) {

        // Original String
        String text = "Bangladesh";

        // USE: String এর নির্দিষ্ট অংশ কেটে বের করা
        // startIndex = 0, endIndex = 4 → index 0 থেকে 3 পর্যন্ত (4 excluded)
        String sub = text.substring(0, 4); // "Bang"

        // print cropped value
        System.out.println("Substring = " + sub);
    }

}
