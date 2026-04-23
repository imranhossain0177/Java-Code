public class SumEven {
    public static void main(String[] args) {

        int sum = 0; // যোগফল রাখার জন্য variable

        for (int i = 1; i <= 100; i++) {
            sum = sum + (i * 2); // even নাম্বার যোগ করা
        }

        System.out.println("Sum = " + sum);
    }
}
