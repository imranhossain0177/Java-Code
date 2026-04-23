import org.json.simple.JSONObject;   // JSON object তৈরি করার জন্য library
import java.io.FileWriter;           // File এ data লিখার জন্য
import java.io.IOException;          // File error handle করার জন্য

public class WriteJSONExample {      // Class name

    public static void writeJSONFile() throws IOException {

        // Employee object তৈরি করা হচ্ছে (main JSON object)
        JSONObject empObj = new JSONObject();

        // JSON এ key-value pair add করা হচ্ছে
        empObj.put("name", "Mr. Shajib");              // employee name
        empObj.put("Department", "IT");                // department
        empObj.put("Designation", "Software Engineer");// designation

        // address এর জন্য nested JSON object তৈরি
        JSONObject addressObj = new JSONObject();

        // address এর ভিতরের data
        addressObj.put("present_address", "Badda,Gulshan-1");
        addressObj.put("PO", "Gulshan");
        addressObj.put("Area", "Gulshan-1");

        // address object main employee JSON এ add করা
        empObj.put("address", addressObj);

        // phone number add করা
        empObj.put("phone_number", "01620141540");

        // FileWriter object create করা হচ্ছে
        // Employee.json file এ data write হবে
        FileWriter file = new FileWriter("./src/main/resources/Employee.json");

        // JSON object কে String এ convert করে file এ লেখা হচ্ছে
        file.write(empObj.toJSONString());

        // buffer clear করে data properly file এ save করা
        file.flush();

        // console এ JSON print করা
        System.out.print(empObj);
    }
}