 abstract class Food {
    //instance variable
    String foodname;
    //constructor
    Food(String foodname){
        this.foodname = foodname;
    }
    // abstract method
    abstract void prepareFood();
    
}
//child class
class Pizza extends Food{
    //constructor
    Pizza(){
        super("Pizza");
    }
    //method
    @Override
    void prepareFood(){
        System.out.println("preparing"+ foodname);
        System.out.println("adding cheese");
        System.out.println(foodname+" ready");
    }
}
class burger extends Food{
    //constructor
    burger(){
        super("burger");
    }
    //
    @Override
    void prepareFood(){
        System.out.println("preparing "+foodname);
        System.out.println("adding veggies");
        System.out.println(foodname+" readdy!");

    }
}
public class Main{
    public static void main(String args[]){
        Food f1 = new Pizza();
        Food f2 = new burger();
        //calling
        f1.prepareFood();
        System.out.println();
        f2.prepareFood();
    }
}
