class employee {
    void calbouns(double salary){
        System.out.println("employee bonus");
    }
}
class manager extends employee{
    @Override
    void calbouns(double salary){
        double bouns = salary*15/100;
        System.out.println("the bonus is "+ bouns);
    }
}
public class Main{
    public static void main(String args[]){
        manager m = new manager();
        m.calbouns(35000);

    }
}