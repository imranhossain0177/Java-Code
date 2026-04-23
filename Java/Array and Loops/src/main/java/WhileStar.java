public class WhileStar {
    public static void main(String[] args) {

        int i = 1; // row control

        while (i <= 5) {

            int j = 1; // column control

            while (j <= i) {
                System.out.print("*");
                j++; // inner loop control
            }

            System.out.println(); // new line
            i++; // outer loop control
        }
    }
}
