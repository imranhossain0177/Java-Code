public class MyPolymorphism {
    public static void main(String[] args){
        Birds birds = new Birds();
        birds.talk(); // Birds class method

        Birds parrot = new Parrot();
        parrot.talk(); // overridden method call from Parrot class
    }
}

class Birds {
    public void talk(){
        System.out.println("Birds can't talk");
    }
}

class Parrot extends Birds {
    public void talk(){
        System.out.println("Parrot can talk"); // override parent method
    }
}
//Polymorphism → same method নাম but behavior different
//Overriding → parent method change করে child method define করা