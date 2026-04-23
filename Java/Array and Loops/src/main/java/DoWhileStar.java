public class DoWhileStar {
    public static void main(String[] args) {

        int i = 1; // row control

        do {
            int j = 1; // column control

            do {
                System.out.print("*"); // star print
                j++;
            } while (j <= i);         // inner loop

            System.out.println();       // new line
            i++;
        } while (i <= 3);              // outer loop
    }
}
