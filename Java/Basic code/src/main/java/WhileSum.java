public class WhileSum {
    public static void main(String[] args) {

        int i = 1;   // শুরু
        int sum = 0; // যোগফল রাখার variable

        while (i <= 100) {

            sum = sum + i; // sum এ i যোগ
            i++;           // i বাড়ানো
        }

        System.out.println("Sum = " + sum);
    }
}
