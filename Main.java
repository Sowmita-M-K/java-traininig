class calculator{
    int add(int a,int b){
        return a+b;
    }
    int add(int a,int b , int c){
        return a+b+c;
    }
    double add(double a,double b){
        return a+b;
    }
    double add (int a,double b){
        return a+b;
    }
    double add(double b , int a){
        return b+a;
    }
}
public class Main{
    public static void main(String[] args){
        calculator c = new calculator();
        System.out.println("return the 2 add"+ c.add(10,20));
        System.out.println("retuen the 3 sum"+c.add(10,20,30));
        System.out.println("return the double add"+c.add(10.29,12.12));
        System.out.println("return the diff add"+c.add(10,12.012));
        System.out.println("return the diff add"+c.add(10.123,12.012));

    }
}