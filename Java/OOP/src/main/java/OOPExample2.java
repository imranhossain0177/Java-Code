// Main class
public class OOPExample2 {
    public static void main(String[] args){

        // ================= Default Constructor =================
        Person p = new Person(); // Object create → Default constructor call
        p.showInfo();            // Call method to show info

        // ================= Parameterized Constructor =================
        Product laptop = new Product("Laptop", 50000);
        laptop.showProduct();     // Show product info

        // ================= Inheritance =================
        Employee emp = new Employee();
        emp.work();              // Parent method inherited
        emp.salary();            // Child class method

        // ================= Polymorphism =================
        Vehicle vehicle = new Vehicle();  // Parent reference
        Vehicle car = new Car();          // Parent reference to child object
        vehicle.move();                   // Parent method
        car.move();                       // Overridden method → Child method call

        // ================= Encapsulation =================
        BankAccount account = new BankAccount();
        account.setBalance(2000);       // Use setter
        System.out.println("Balance: "+ account.getBalance()); // Use getter

        // ================= Abstraction =================
        Food pizza = new Pizza();
        pizza.cook();                 // Abstract method overridden
        Food burger = new Burger();
        burger.cook();

        // ================= Interface =================
        Shape triangle = new Triangle();
        Shape square = new Square();
        triangle.draw();
        square.draw();
    }
}

// ================= Default Constructor =================
class Person {
    String name;

    // Default constructor
    public Person(){
        this.name = "Alice"; // Assign default name
        System.out.println("Default constructor called");
    }

    public void showInfo(){
        System.out.println("Person name: "+ name);
    }
}

// ================= Parameterized Constructor =================
class Product {
    String name;
    int price;

    // Constructor with parameters
    public Product(String name, int price){
        this.name = name;
        this.price = price;
    }

    public void showProduct(){
        System.out.println("Product: "+name+", Price: "+price);
    }
}

// ================= Inheritance =================
class Worker {
    public void work(){
        System.out.println("Worker is working");
    }
}

class Employee extends Worker {
    public void salary(){
        System.out.println("Employee gets salary");
    }
}

// ================= Polymorphism =================
class Vehicle {
    public void move(){
        System.out.println("Vehicle is moving");
    }
}

class Car extends Vehicle {
    public void move(){  // Overriding method
        System.out.println("Car is driving on the road");
    }
}

// ================= Encapsulation =================
class BankAccount {
    private int balance; // private variable → direct access forbidden

    // Getter method
    public int getBalance(){ return balance; }

    // Setter method
    public void setBalance(int balance){ this.balance = balance; }
}

// ================= Abstraction =================
abstract class Food {
    abstract void cook(); // abstract method → must override
}

class Pizza extends Food {
    void cook(){
        System.out.println("Cooking Pizza");
    }
}

class Burger extends Food {
    void cook(){
        System.out.println("Cooking Burger");
    }
}

// ================= Interface =================
interface Shape {
    void draw(); // interface method → must implement
}

class Triangle implements Shape {
    public void draw(){
        System.out.println("Drawing Triangle");
    }
}

class Square implements Shape {
    public void draw(){
        System.out.println("Drawing Square");
    }
}