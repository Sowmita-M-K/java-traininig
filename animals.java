abstract class animals {
    abstract void sound();
}
class Dog extends animals{
    @Override
    void sound(){
        System.out.println("dog barks");
    }
}
class cat extends animals{
    @Override
    void sound(){
        System.out.println("cat memows");
    }
}
public class Main{
    public static void main(String args[]){
        Dog d = new Dog();
        cat c = new cat();
        d.sound();
        c.sound();
    }
}
