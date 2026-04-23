import java.io.FileReader;   // File থেকে character read করার জন্য এই class ব্যবহার করা হয়
import java.io.IOException;  // File related error handle করার জন্য

public class FileReadExample {  // Class name (Java program এর container)

    // Method: File থেকে data read করার জন্য
    public static void readFile() throws IOException {

        // FileReader object তৈরি করা হচ্ছে
        // "MyFile.txt" → যে file থেকে data read করবো
        FileReader reader = new FileReader("MyFile.txt");

        // character variable তৈরি করা হয়েছে
        // এখানে file থেকে read করা character temporarily রাখা হবে
        int character;

        // reader.read() → file থেকে ১টা করে character read করে
        // যদি file শেষ হয়ে যায় তাহলে -1 return করে
        while ((character = reader.read()) != -1) {

            // character integer হিসেবে আসে
            // তাই (char) দিয়ে character এ convert করা হয়েছে
            System.out.print((char) character);

        }

        // file read শেষ হলে অবশ্যই close করতে হবে
        reader.close();
    }

    public static void main(String[] args) throws IOException {

        // readFile method call করা হচ্ছে
        readFile();

    }
}