public class MyInheritance {
    public static void main(String[] args){
        Fish animal = new Fish(); // child class object
        animal.talk();            // parent method call
        animal.breeds("fish");    // parent method call
    }
}

// Parent class
class Animal {
    public void talk(){
        System.out.println("Animals can't talk");
    }
    public void breeds(String animal){
        System.out.println(animal + " gives birth " + animal);
    }
}

// Child class
class Fish extends Animal {
    // Fish class automatically Animal class এর properties পায়
}
//Inheritance → একটি class অন্য class এর property/method reuse করতে পারে
//Fish extends Animal → Fish class এখন Animal class এর methods use করতে পারে