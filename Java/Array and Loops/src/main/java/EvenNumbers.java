public class EvenNumbers {
    public static void main(String[] args) {

        for (int i = 1; i <= 100; i++) {

            // যদি 2 দিয়ে ভাগ করলে remainder 0 হয় → even
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
    }
}
