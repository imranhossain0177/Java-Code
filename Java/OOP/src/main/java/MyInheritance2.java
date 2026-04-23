public class MyInheritance2 {
    public static void main(String[] args){
        Fish fish = new Fish();
        fish.check(); // call check method
    }
}

class Animal {
    public void talk(){
        System.out.println("Animals can't talk");
    }
}

class Fish extends Animal {
    public void talk(){
        System.out.println("Fish can't talk"); // override method
    }

    public void check(){
        super.talk(); // parent class method call
        // talk(); // call child method
    }
}
//super → parent class method/property access করার জন্য
//Child method override করলে parent call করতে super.methodName() ব্যবহার করা হয়