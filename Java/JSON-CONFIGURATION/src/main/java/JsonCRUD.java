import org.json.simple.JSONArray;      // JSONArray class import
import org.json.simple.JSONObject;     // JSONObject class import
import org.json.simple.parser.JSONParser; // JSON parser import
import java.io.FileReader;              // File read করার জন্য
import java.io.FileWriter;              // File write করার জন্য
import java.io.IOException;             // IOException handle করার জন্য
import org.json.simple.parser.ParseException; // JSON parse exception

public class JSONCRUDExample {

    public static void main(String[] args) throws IOException, ParseException {
        String fileName = "employees.json"; // JSON file path

        // =================== WRITE JSON (Add initial data) ===================
        JSONArray employees = new JSONArray(); // JSONArray create

        // প্রথম employee JSON object তৈরি
        JSONObject emp1 = new JSONObject();
        emp1.put("id", 1);
        emp1.put("name", "Imran");
        emp1.put("department", "IT");

        // দ্বিতীয় employee JSON object তৈরি
        JSONObject emp2 = new JSONObject();
        emp2.put("id", 2);
        emp2.put("name", "Rahim");
        emp2.put("department", "QA");

        // JSONArray এ add করা
        employees.add(emp1);
        employees.add(emp2);

        // JSON file এ write করা
        FileWriter file = new FileWriter(fileName);
        file.write(employees.toJSONString()); // JSONArray → string
        file.flush();
        file.close();

        System.out.println("Initial JSON written:");
        System.out.println(employees);
        System.out.println("--------------------------------------------------");

        // =================== READ JSON ===================
        JSONParser parser = new JSONParser();
        JSONArray empArray = (JSONArray) parser.parse(new FileReader(fileName));

        System.out.println("Reading JSON file:");
        for (Object obj : empArray) {
            JSONObject emp = (JSONObject) obj;
            System.out.println("ID: " + emp.get("id") + ", Name: " + emp.get("name") + ", Dept: " + emp.get("department"));
        }
        System.out.println("--------------------------------------------------");

        // =================== UPDATE JSON ===================
        JSONObject empToUpdate = (JSONObject) empArray.get(0); // প্রথম employee pick করা
        empToUpdate.put("name", "Imran Hossain"); // নাম update করা
        empToUpdate.put("department", "SQA");     // department update করা

        // file update করা
        FileWriter fileUpdate = new FileWriter(fileName);
        fileUpdate.write(empArray.toJSONString());
        fileUpdate.flush();
        fileUpdate.close();

        System.out.println("After Update:");
        System.out.println(empArray);
        System.out.println("--------------------------------------------------");

        // =================== DELETE JSON ===================
        empArray.remove(1); // দ্বিতীয় employee delete করা

        // file update করা
        FileWriter fileDelete = new FileWriter(fileName);
        fileDelete.write(empArray.toJSONString());
        fileDelete.flush();
        fileDelete.close();

        System.out.println("After Delete:");
        System.out.println(empArray);
        System.out.println("--------------------------------------------------");
    }
}