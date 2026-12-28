class vehicle {
    void sound(){
        System.out.println("start");
    }
}
class bike extends vehicle{
    @Override
    void sound(){
        System.out.println("bike sounds");
    }
}
class car extends vehicle{
    @Override
    void sound(){
        System.out.println("car sounds");
    }
}
class bus extends vehicle{
    @Override
    void sound(){
        System.out.println("bus sounds");
    }
}
public class Main{
    public static void main(String args[]){
        bike b = new bike();
        car c = new car();
        bus s = new bus();
        b.sound();
        c.sound();
        s.sound();
    }
}
