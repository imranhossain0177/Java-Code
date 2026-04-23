import java.util.Scanner;

public class OOPMenuExample {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("\n====== OOP Features Menu ======");
            System.out.println("1. Default Constructor");
            System.out.println("2. Parameterized Constructor");
            System.out.println("3. Inheritance");
            System.out.println("4. Polymorphism");
            System.out.println("5. Encapsulation");
            System.out.println("6. Abstraction");
            System.out.println("7. Interface");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch(choice){
                case 1:
                    Person p = new Person();   // Default constructor example
                    p.showInfo();
                    break;

                case 2:
                    Product laptop = new Product("Laptop", 50000); // Parameterized constructor
                    laptop.showProduct();
                    break;

                case 3:
                    Employee emp = new Employee(); // Inheritance example
                    emp.work();                     // Parent method
                    emp.salary();                   // Child method
                    break;

                case 4:
                    Vehicle vehicle = new Vehicle(); // Polymorphism example
                    Vehicle car = new Car();
                    vehicle.move();                 // Parent method
                    car.move();                     // Overridden child method
                    break;

                case 5:
                    BankAccount account = new BankAccount(); // Encapsulation
                    account.setBalance(2000);
                    System.out.println("Balance: " + account.getBalance());
                    break;

                case 6:
                    Food pizza = new Pizza();      // Abstraction
                    pizza.cook();
                    Food burger = new Burger();
                    burger.cook();
                    break;

                case 7:
                    Shape triangle = new Triangle(); // Interface
                    Shape square = new Square();
                    triangle.draw();
                    square.draw();
                    break;

                case 0:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

// ================= Default Constructor =================
class Person {
    String name;

    public Person(){
        this.name = "Alice"; // Assign default name
        System.out.println("Default constructor called");
    }

    public void showInfo(){
        System.out.println("Person name: " + name);
    }
}

// ================= Parameterized Constructor =================
class Product {
    String name;
    int price;

    public Product(String name, int price){
        this.name = name;
        this.price = price;
    }

    public void showProduct(){
        System.out.println("Product: " + name + ", Price: " + price);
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
    private int balance; // private → direct access forbidden

    public int getBalance(){ return balance; }
    public void setBalance(int balance){ this.balance = balance; }
}

// ================= Abstraction =================
abstract class Food {
    abstract void cook();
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
    void draw();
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