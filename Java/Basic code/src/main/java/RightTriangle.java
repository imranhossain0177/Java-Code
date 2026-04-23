public class RightTriangle {
    public static void main(String[] args) {

        for (int i = 1; i <= 5; i++) {

            // প্রতিটা row তে i সংখ্যক *
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
