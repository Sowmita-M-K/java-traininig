class students {
    int t;
    int calculate(int a,int b,int c,int d){
        t = a+b+c+d;
        return t;
    }
    float calculate(int f){
        float av = (float)t/f;
        return av;
    }
}
public class Main{
    public static void main(String args[]){
        students cal = new students();
        System.out.println("total marks is"+ cal.calculate(12,30,40,50));
        System.out.println("average marks is"+cal.calculate(4));
    }


}
