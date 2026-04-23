public class PrimeCheck {
    public static void main(String[] args) {

        int number = 7;
        boolean isPrime = true;

        // 2 থেকে number-1 পর্যন্ত চেক
        for (int i = 2; i < number; i++) {

            if (number % i == 0) {
                isPrime = false; // ভাগ গেলে prime না
                break;
            }
        }

        if (isPrime && number > 1) {
            System.out.println("Prime Number");
        } else {
            System.out.println("Not Prime Number");
        }
    }
}
