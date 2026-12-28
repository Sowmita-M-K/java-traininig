interface employee{
    void working();
}
interface student{
    void studing();
}
class persons implements employee,student{
    public void working(){
        System.out.println("its employee are working");
    }
    public void studing(){
        System.out.println("its a student studing");
    }
}
public class Main{
    public static void main(String args[]){
        persons p = new persons();
        p.working();
        p.studing();
    }
}