import java.util.Scanner;

public class DoWhileSum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int number;

        System.out.println("Enter numbers (-1 to stop):");

        do {
            number = sc.nextInt(); // user input

            if (number != -1) {   // -1 ছাড়া যোগ
                sum += number;
            }

        } while (number != -1);   // loop condition

        System.out.println("Total Sum = " + sum);
    }
}
