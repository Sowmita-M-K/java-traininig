class animals {
    void eat(){
        System.out.println("animal is eating");
    }  
}
class cat extends animal{
    void meow(){
        System.out.println("cat is meowing");
    }
}
class dog extends animal{
    void bark(){
        System.out.println("dog is barking");
    }
}
public class Main{
    public static void main(String args[]){
        cat c = new cat();
        dog d = new dog();
        c.eat();
        d.eat();
        d.bark();
        c.meow();

    }
}
