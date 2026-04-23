public class MyOverloading {
    public static void main(String[] args){
        Salary salary = new Salary();
        int mySalary = salary.mySalary(5, 2); // call 2-param method
        System.out.println(mySalary);
    }
}

class Salary {
    public int mySalary(int hour){
        return hour * 500; // calculate salary
    }

    public int mySalary(int hour, int overtime){
        return (hour * 500) + (overtime * 1000); // calculate salary with overtime
    }
}
//Method overloading → same method নাম but different parameter
//Compile time polymorphism