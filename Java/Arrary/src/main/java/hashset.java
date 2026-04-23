import java.util.HashSet; // HashSet class import

public class hashset { // Class name

    public static void main(String[] args) {

        // String টাইপের HashSet তৈরি
        HashSet<String> cars = new HashSet<String>();

        // HashSet এ element add করা
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("BMW");   // Duplicate, তাই add হবে না
        cars.add("Mazda");

        // পুরো HashSet print
        System.out.println(cars);
    }
}
//HashSet আসলে কী?
//
//👉 HashSet হলো Java এর এমন একটা collection
//
//❌ Duplicate allow করে না
//
//❌ Order maintain করে না
//
//✅ Search খুব fast