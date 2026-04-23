public class Factorial {
    public static void main(String[] args) {

        int number = 5;     // যেই নাম্বারের factorial
        int fact = 1;       // factorial শুরু হয় 1 দিয়ে

        for (int i = 1; i <= number; i++) {
            fact = fact * i; // factorial calculation
        }

        System.out.println("Factorial = " + fact);
    }
}
