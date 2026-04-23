public class StringBuilderExample {
    public static void main(String[] args) {

        // USE: StringBuilder create করা হচ্ছে
        // StringBuilder অনেক efficient যখন বার বার String modify করতে হবে
        StringBuilder sb = new StringBuilder();

        // append() ব্যবহার করে String add করা
        sb.append("Hello");   // "Hello"
        sb.append(" ");       // space add করা
        sb.append("Java");    // "Hello Java"

        // StringBuilder → String convert করে print করা
        System.out.println(sb.toString());
    }
}
