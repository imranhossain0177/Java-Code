import java.util.Random;
import java.util.Scanner;

public class WhileRandomGame {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); // user input
        Random rand = new Random();          // random number generator

        int score = 0; // total point

        // game 10 বার চলবে
        for (int i = 1; i <= 10; i++) {

            // 1 থেকে 10 এর মধ্যে 2টা random number
            int random1 = rand.nextInt(10) + 1;
            int random2 = rand.nextInt(10) + 1;

            System.out.print("Round " + i + " - Enter a number (1 to 10): ");
            int userInput = sc.nextInt(); // user input

            // user input match করছে কিনা
            if (userInput == random1 || userInput == random2) {
                score++; // correct হলে 1 point
                System.out.println("Correct! +1 point");
            } else {
                System.out.println("Wrong!");
            }
        }

        // final score
        System.out.println("Total Score: " + score);
    }
}
