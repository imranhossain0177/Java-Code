public class IndexOfNotFound {
    public static void main(String[] args) {

        String text = "Hello World";

        // 'z' নাই তাই -1 return হবে
        int index = text.indexOf("z");

        System.out.println(index); // -1
    }
}
