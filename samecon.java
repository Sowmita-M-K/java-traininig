public class samecon {
    String name;
    int age ;
    String dept;
    String place;
    //constructor 1: no aruguments
    samecon(){
        name ="unknown";
        age = 0;
        dept ="unknown";
    }
    //constructor 2 : 1 arguments
    samecon(String n){
        name =n;
        age =20;
        dept="cse";

    }
    //constructor 3 : 2 arguments
    samecon(String n,int a){
        name =n;
        age =a;
        dept ="AI&DS";
    }
    //constructor 4: 3Arguments
    samecon(String n,int a,String s ){
        name =n;
        age =a;
        dept = s;
    }
    //constructor 5: 4 arguments
    samecon(String n,int a,String s,String p){
        name =n;
        age =a;
        dept = s;
        place = p;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(dept);
        System.out.println(place);
    }
    public static void main(String args[]){
        samecon s1 = new samecon();
        samecon s2 = new samecon("sowmi");
        samecon s3 = new samecon("sowmi",25);
        samecon s4 = new samecon("sowmi",25,"AI&DS");
        samecon s5 = new samecon("sowmi",25,"AI&S","MODDAKURICHI");
        s1.display();
        s2.display();
        s3.display();
        s4.display();
        s5.display();

    }
    
}
