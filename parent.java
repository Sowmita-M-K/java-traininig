class parent {
    String name ="parent";   
}
class child extends parent{
    String name = "child";
    void display(){
        System.out.println(name);
        System.out.println(super.name);
    }

}
public class Main{
    public static void main(String[] args){
        child c = new child();
        c.display();
    }
}
