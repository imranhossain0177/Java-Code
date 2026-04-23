import java.util.Scanner;

public class DoWhilePrime {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = sc.nextInt();

        int i = 2;
        boolean isPrime = true;

        if (number <= 1) {
            isPrime = false; // 1 বা 0 prime নয়
        } else {
            do {
                if (number % i == 0) {
                    isPrime = false;
                    break;
                }
                i++;
            } while (i < number);
        }

        if (isPrime) {
            System.out.println(number + " is Prime");
        } else {
            System.out.println(number + " is Not Prime");
        }
    }
}
