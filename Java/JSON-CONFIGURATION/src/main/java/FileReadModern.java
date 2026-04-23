import java.io.IOException;     // File related error handle করার জন্য
import java.nio.file.Files;     // File read/write করার utility class
import java.nio.file.Path;      // File path represent করার class
import java.nio.file.Paths;     // Path object create করার জন্য

public class FileReadModern {   // Class name

    public static void main(String[] args) throws IOException {

        // filePath variable এ file এর location রাখা হচ্ছে
        // ./ মানে current project folder
        // src/main/resources/test.txt → project এর ভিতরের file path
        Path filePath = Paths.get("./src/main/resources/test.txt");

        try {

            // Files.readString() method পুরো file একবারে String হিসেবে read করে
            // Java 11 থেকে এই method available
            String content = Files.readString(filePath);

            // file এর content print করা হচ্ছে
            System.out.println(content);

        } catch (IOException e) {

            // যদি file read করতে কোনো error হয়
            // যেমন file না থাকলে
            e.printStackTrace(); // error details print করবে
        }

    }
}