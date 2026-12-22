class animal {
    void eat(){
        System.out.println("animal is eating");
    }
    
}
class dog extends animal{
    void bark(){
        System.out.println("dog id barking");
    }
}
public class Main{
    public static void main(String[] args) {
        dog d = new dog();
        d.eat();
        d.bark();
    }}

