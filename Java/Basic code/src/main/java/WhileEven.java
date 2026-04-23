public class WhileEven {
    public static void main(String[] args) {

        int i = 1; // শুরু

        while (i <= 20) {

            // যদি 2 দিয়ে ভাগ যায় তাহলে even
            if (i % 2 == 0) {
                System.out.println(i);
            }

            i++; // loop control
        }
    }
}
