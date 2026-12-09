import java.util.Scanner;
public class ifprac {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a marks current cgpa: ");
        double cgpa = sc.nextDouble();
        if(cgpa>=8.5){
            System.out.println("scolarship is eligeable , cogragulation");
        }
    }
    
}
