public class SquareStar {
    public static void main(String[] args) {

        // row loop
        for (int i = 1; i <= 5; i++) {

            // column loop
            for (int j = 1; j <= 5; j++) {
                System.out.print("*");
            }

            // new line after each row
            System.out.println();
        }
    }
}
