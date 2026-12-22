class vechile{
    void car(){
         String type = " car";
         String name = "breeza";
         System.out.println(type);
         System.out.println(name);
    }   
}
class breeza extends vechile{
    void settings(){
        double meil = 18.5;
        String colour = "white";
        System.out.println(meil);
        System.out.println(colour);
    }
}
class intro extends breeza{
    void introd(){
        System.out.println("it handle very smooth and fast , clean amd more epressive cars and look neatly ");
    }
}
public class Main{
    public static void main(String args[]){
        
        intro i = new intro();
        i.car();
        i.settings();
        i.introd();

    }
}