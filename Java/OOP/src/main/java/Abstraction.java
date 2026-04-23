public class MyFood {
    public static void main(String[] args){
        Food biriani = new Biriani();
        biriani.cookFood();

        Food khichuri = new Khichuri();
        khichuri.cookFood();

        // Anonymous object
        Food food = new Food(){
            @Override
            void cookFood(){
                System.out.println("Cooking food");
            }
        };
        food.cookFood();
    }
}

abstract class Food {
    abstract void cookFood(); // abstract method → must override
}

class Biriani extends Food {
    void cookFood(){ System.out.println("Cooking biriani"); }
}

class Khichuri extends Food {
    void cookFood(){ System.out.println("Cooking khichuri"); }
}
//Abstract class → object তৈরি করা যায় না
//Abstract method → subclass এ override করতে হবে