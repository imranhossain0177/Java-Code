public class ExtractNumbers {

    public static void main(String[] args) {

        // 1. Original message containing numbers
        String str = "The price of this shirt is 500 tk and VAT is 75 Tk";

        // 2. Replace all non-digit characters with space
        // [^\\d] → anything NOT a digit
        str = str.replaceAll("[^\\d]", " ");

        // 3. Remove leading and trailing spaces
        str = str.trim();

        // 4. Replace multiple spaces with single space
        str = str.replaceAll(" +", " ");

        // 5. Split the string by space to get numbers
        String[] arr = str.split(" ");

        // 6. Convert the first number to double → shirt price
        double shirt_price = Double.parseDouble(arr[0]);

        // 7. Convert the second number to double → VAT
        double vat = Double.parseDouble(arr[1]);

        // 8. Calculate total
        double total = shirt_price + vat;

        // 9. Print total price
        System.out.println("Total price = " + total);
    }
}