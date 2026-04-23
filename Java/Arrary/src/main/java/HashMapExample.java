import java.util.HashMap; // HashMap class import

public class HashMapExample { // Class name

    public static void main(String[] args) {

        // ===============================
        // Example 1: Integer -> String
        // ===============================

        // HashMap তৈরি (Key = Integer, Value = String)
        HashMap<Integer, String> map = new HashMap<Integer, String>();

        // Key-Value pair add করা
        map.put(0, "Dhaka");
        map.put(1, "Ctg");
        map.put(2, "Barisal");

        // key = 1 এর value print করা
        System.out.println(map.get(1)); // Output: Ctg


        // ===============================
        // Example 2: String -> String
        // ===============================

        // Country -> Capital HashMap
        HashMap<String, String> capitalCities = new HashMap<String, String>();

        // Key = Country, Value = Capital City
        capitalCities.put("Norway", "Oslo");
        capitalCities.put("USA", "Washington DC");
        capitalCities.put("England", "London");

        // পুরো HashMap print
        System.out.println(capitalCities);
    }
}
//HashMap লাগে যখন কোনো একটা value, আরেকটা value দিয়ে খুঁজতে হয়