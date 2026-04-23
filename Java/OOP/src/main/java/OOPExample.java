// Main class
public class OOPExample {

    public static void main(String[] args){

        // ================= Default Constructor =================
        Person p = new Person(); // Object create → Default constructor call
        p.showInfo();            // Call method to show info

        // ================= Parameterized Constructor =================
        Product shirt = new Product("Shirt", 500);
        shirt.showProduct();     // Show product info

        // ================= Inheritance =================
        Dog dog = new Dog();
        dog.sound();             // Child class can call parent method
        dog.bark();              // Child class method

        // ================= Polymorphism =================
        Animal animal = new Animal();  // Parent reference
        Animal cat = new Cat();        // Parent reference to child object
        animal.sound();                // Parent method
        cat.sound();                   // Overridden method → Child method call

        // ================= Encapsulation =================
        BankAccount account = new BankAccount();
        account.setBalance(1000);       // Use setter
        System.out.println("Balance: "+ account.getBalance()); // Use getter

        // ================= Abstraction =================
        Food biriani = new Biriani();
        biriani.cook();                 // Abstract method overridden
        Food khichuri = new Khichuri();
        khichuri.cook();

        // ================= Interface =================
        Shape circle = new Circle();
        Shape rectangle = new Rectangle();
        circle.draw();
        rectangle.draw();
    }
}

// ================= Default Constructor =================
class Person {
    String name;

    // Default constructor
    public Person(){
        this.name = "John Doe"; // Assign default name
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
class AnimalClass {
    public void sound(){
        System.out.println("Some generic animal sound");
    }
}

class Dog extends AnimalClass {
    public void bark(){
        System.out.println("Dog barks: Woof Woof");
    }
}

// ================= Polymorphism =================
class Animal {
    public void sound(){
        System.out.println("Animal makes sound");
    }
}

class Cat extends Animal {
    public void sound(){  // Overriding method
        System.out.println("Cat meows: Meow Meow");
    }
}

// ================= Encapsulation =================
class BankAccount {
    private int balance; // private variable → direct access not allowed

    // Getter method
    public int getBalance(){ return balance; }

    // Setter method
    public void setBalance(int balance){ this.balance = balance; }
}

// ================= Abstraction =================
abstract class Food {
    abstract void cook(); // abstract method → must override
}

class Biriani extends Food {
    void cook(){
        System.out.println("Cooking Biriani");
    }
}

class Khichuri extends Food {
    void cook(){
        System.out.println("Cooking Khichuri");
    }
}

// ================= Interface =================
interface Shape {
    void draw(); // interface method → must implement
}

class Circle implements Shape {
    public void draw(){
        System.out.println("Drawing Circle");
    }
}

class Rectangle implements Shape {
    public void draw(){
        System.out.println("Drawing Rectangle");
    }
}
