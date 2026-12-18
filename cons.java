class cons {
    String name;
    int age;
    //paramaterized constructor
    cons(String n,int a){
        name =n;
        age =a ;
    }
    void display(){
        System.out.println("students name: "+name);
        System.out.println("Students age:"+age);

    }
    

  public static void main(String[]args){
    cons s1 = new cons("ABC",21);
    cons s2 = new cons("xyz",20);
    
    s1.display();
    s2.display();
  }
}
