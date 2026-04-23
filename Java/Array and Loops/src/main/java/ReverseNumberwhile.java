public class ReverseNumberwhile {
    public static void main(String[] args) {

        int number = 123; // original number
        int reverse = 0;  // reverse number

        while (number != 0) {

            int digit = number % 10;       // last digit বের
            reverse = reverse * 10 + digit; // reverse বানানো
            number = number / 10;           // last digit বাদ
        }

        System.out.println("Reverse = " + reverse);
    }
}
