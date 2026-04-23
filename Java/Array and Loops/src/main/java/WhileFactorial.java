public class WhileFactorial {
    public static void main(String[] args) {

        int number = 5; // যেই নাম্বারের factorial
        int fact = 1;   // factorial শুরু 1 দিয়ে

        while (number >= 1) {

            fact = fact * number; // factorial calculation
            number--;             // number কমানো
        }

        System.out.println("Factorial = " + fact);
    }
}
