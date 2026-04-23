public class WhilePrime {
    public static void main(String[] args) {

        int number = 7;
        int i = 2;
        boolean isPrime = true;

        // 2 থেকে number-1 পর্যন্ত চেক
        while (i < number) {

            if (number % i == 0) {
                isPrime = false; // ভাগ গেলে prime না
                break;
            }

            i++;
        }

        if (isPrime && number > 1) {
            System.out.println("Prime Number");
        } else {
            System.out.println("Not Prime Number");
        }
    }
}
