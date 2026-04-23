public class PrintPrime {
    public static void main(String[] args) {

        int n = 50; // এখানে n যেকোনো নাম্বার দিতে পারো

        for (int i = 2; i <= n; i++) {

            boolean isPrime = true;

            // prime চেক
            for (int j = 2; j < i; j++) {

                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.println(i);
            }
        }
    }
}
