import org.json.simple.JSONArray;       // JSON Array handle করার জন্য import
import org.json.simple.JSONObject;      // JSON Object handle করার জন্য import
import org.json.simple.parser.JSONParser; // JSON parse করার জন্য import
import org.json.simple.parser.ParseException; // Parse error handle করার জন্য import

import java.io.FileReader;  // File read করার জন্য
import java.io.FileWriter;  // File write করার জন্য
import java.io.IOException; // File I/O exception handle করার জন্য

public class JSONFileCRUD {

    // =================== 1️⃣ Write single JSON Object ===================
    public static void writeJSONFile() throws IOException {
        JSONObject empObj = new JSONObject(); // একটি JSON Object create

        empObj.put("name", "Mr. Shajib"); // key-value add
        empObj.put("Department", "IT");
        empObj.put("Designation", "Software Engineer");

        JSONObject addressObj = new JSONObject(); // Nested JSON object for address
        addressObj.put("present_address", "Badda,Gulshan-1");
        addressObj.put("PO", "Gulshan");
        addressObj.put("Area", "Gulshan-1");

        empObj.put("address", addressObj); // address add to employee object
        empObj.put("phone_number", "01620141540"); // phone number add

        // Write JSON Object to file
        FileWriter file = new FileWriter("./src/main/resources/Employee.json");
        file.write(empObj.toJSONString()); // convert JSON Object to String & write
        file.flush(); // buffer clear
        file.close(); // file properly close

        System.out.println("Single JSON file written:");
        System.out.println(empObj); // console এ দেখাবে
    }

    // =================== 2️⃣ Read single JSON Object ===================
    public static void readJSONFile() throws IOException, ParseException {
        String fileName = "./src/main/resources/Employee.json"; // file path

        JSONParser jsonParser = new JSONParser(); // JSON parser create
        JSONObject jsonObject = (JSONObject) jsonParser.parse(new FileReader(fileName));
        // file read & parse JSON object

        System.out.println("Read single JSON Object:");
        System.out.println(jsonObject); // console এ দেখাবে
    }

    // =================== 3️⃣ Write JSON Array (List) ===================
    public static void writeJSONArray() throws IOException {
        JSONArray empArray = new JSONArray(); // JSON Array create

        JSONObject emp1 = new JSONObject(); // First employee object
        emp1.put("id", "101");
        emp1.put("name", "Imran Hossain");
        emp1.put("section", "A");
        empArray.add(emp1); // add to array

        JSONObject emp2 = new JSONObject(); // Second employee object
        emp2.put("id", "102");
        emp2.put("name", "Rahim Uddin");
        emp2.put("section", "B");
        empArray.add(emp2); // add to array

        // Write array to file
        FileWriter fw = new FileWriter("./src/main/resources/students.json");
        fw.write(empArray.toJSONString());
        fw.flush();
        fw.close();

        System.out.println("JSON Array written:");
        System.out.println(empArray);
    }

    // =================== 4️⃣ Read JSON Array ===================
    public static void readJSONArray(int pos) throws IOException, ParseException {
        String fileName = "./src/main/resources/students.json"; // file path

        JSONParser parser = new JSONParser(); // parser create
        JSONArray jsonArray = (JSONArray) parser.parse(new FileReader(fileName)); // parse file to JSON array

        System.out.println("Full JSON Array:");
        System.out.println(jsonArray); // console print

        JSONObject json = (JSONObject) jsonArray.get(pos); // get specific object by index
        String name = (String) json.get("name");          // read name
        String id = (String) json.get("id");              // read id
        String section = (String) json.get("section");    // read section

        System.out.println("Student at index " + pos + ":");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Section: " + section);
    }

    // =================== 5️⃣ Update JSON Object in List ===================
    public static void updateJSONList(int index, String key, String value) throws IOException, ParseException {
        String fileName = "./src/main/resources/students.json";

        JSONParser parser = new JSONParser();
        JSONArray jsonArray = (JSONArray) parser.parse(new FileReader(fileName)); // read array

        JSONObject jsonObject = (JSONObject) jsonArray.get(index); // get object by index
        jsonObject.put(key, value); // update key-value

        // Write updated array back to file
        FileWriter file = new FileWriter(fileName);
        file.write(jsonArray.toJSONString());
        file.flush();
        file.close();

        System.out.println("Updated JSON Array:");
        System.out.println(jsonArray);
    }

    // =================== 6️⃣ Delete JSON Object from List ===================
    public static void deleteJSONList(int index) throws IOException, ParseException {
        String fileName = "./src/main/resources/students.json";

        JSONParser parser = new JSONParser();
        JSONArray jsonArray = (JSONArray) parser.parse(new FileReader(fileName)); // read array

        jsonArray.remove(index); // remove object by index

        // Write updated array back to file
        FileWriter file = new FileWriter(fileName);
        file.write(jsonArray.toJSONString());
        file.flush();
        file.close();

        System.out.println("Deleted JSON Array:");
        System.out.println(jsonArray);
    }

    // =================== 7️⃣ Search JSON Object by ID ===================
    public static JSONObject searchJSONArray(String searchId) throws IOException, ParseException {
        String filePath = "./src/main/resources/students.json";
        JSONParser parser = new JSONParser();
        JSONArray jsonArray = (JSONArray) parser.parse(new FileReader(filePath)); // read array

        for (Object obj : jsonArray) { // loop through array
            JSONObject jsonObject = (JSONObject) obj; // cast to JSON object
            String id = (String) jsonObject.get("id"); // get id
            if (id.equals(searchId)) { // check match
                return jsonObject; // return found object
            }
        }

        return new JSONObject(); // not found → return empty
    }

    // =================== Main Function ===================
    public static void main(String[] args) throws IOException, ParseException {
        writeJSONFile();               // 1️⃣ Write single JSON object
        readJSONFile();                // 2️⃣ Read single JSON object
        writeJSONArray();              // 3️⃣ Write JSON Array
        readJSONArray(0);              // 4️⃣ Read first object of JSON Array
        updateJSONList(0, "name", "Imran Updated"); // 5️⃣ Update first object
        deleteJSONList(1);             // 6️⃣ Delete second object
        JSONObject student = searchJSONArray("101"); // 7️⃣ Search by ID
        if (!student.isEmpty()) {
            System.out.println("Student Found: " + student);
        } else {
            System.out.println("Student Not Found");
        }
    }

}