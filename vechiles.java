class vechiles {
    void common(){
        System.out.println("vechiles more useful in day to daily life");
    }
}
class car extends vechiles{
    void cars(){
        System.out.println("cars more useful to family drive");
    }  
}
class bike extends vechiles{
    void bikes(){
        System.out.println("bikes is more emotional ");
    }
}
class cycle extends vechiles{
    void cycles(){
        System.out.println("it environment harmful");
    }
}
public class Main{
    public static void main(String args[]){
        cycle y = new cycle();
        bike b = new bike();
        car c = new car();
        y.common();
        b.common();
        c.common();
        y.cycles();
        b.bikes();
        c.cars();

        
    }
}
