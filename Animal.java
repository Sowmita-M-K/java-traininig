class Animal {
    void sound(){
        System.out.println("Animal makes a sound");
    }  
}
class Dog extends Animal{
    @Override
    void sound(){
        System.out.println("dog barks");
    }
}
class cat extends Animal{
    @Override
    void sound(){
        System.out.println("cat memows");
    }
}
public class Main{
    public static void main(String[] args) {
        Dog d = new Dog();
        cat c = new cat();
        d.sound();
        c.sound();
        
    }}

