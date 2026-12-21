public class thisusing {
    String name = "ABC";
    void display(){
        System.out.println(name);
    }
    void show(thisusing s){
        s.display();
    }
    void callDisplay(){
        //paasing current object
        show(this);

    }
    


    public static void main(String[] args) {
    thisusing s1 =new thisusing();
    s1.callDisplay();
   }
}

