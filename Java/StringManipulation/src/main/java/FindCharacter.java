public class FindCharacter {
    public static void main(String[] args) {

        String text = "banana";

        // 'a' প্রথম কোথায় আছে সেটা বের করা
        int pos = text.indexOf("a");

        // যতক্ষণ character পাওয়া যায়
        while (pos != -1) {
            System.out.println("'a' found at index: " + pos);

            // পরের index থেকে আবার খোঁজা
            pos = text.indexOf("a", pos + 1);
        }
    }
}
