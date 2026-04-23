public class DefaultConstructor {
    // Default constructor - parameter ছাড়া constructor
    public DefaultConstructor() {
        System.out.println("Calling default constructor"); // constructor call হলে message print হবে
    }

    public static void main(String[] args) {
        DefaultConstructor defaultConstructor = new DefaultConstructor();
        // class object create হলে automatically default constructor call হবে
    }
}
//Constructor হচ্ছে class-এর method যা object create করার সময় automatic run হয়।
//Default constructor → কোনো parameter নেই।