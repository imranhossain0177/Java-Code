public class FunctionReturnExample3 {

    // Function: returns greeting message
    static String greetUser(String name) {
        return "Hello " + name + "!"; // return string
    }

    public static void main(String[] args) {
        String msg = greetUser("Imran"); // call function
        System.out.println(msg);         // print returned string
    }
}
