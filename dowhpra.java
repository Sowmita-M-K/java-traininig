import java.util.Scanner;
public class dowhpra {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int choice ;
        do{
            System.out.println("----MENU CARD----");
            System.out.println("chicken rice  100/-");
            System.out.println("noodels 150/-");
            System.out.println("chick gravy 50/-");
            System.out.println("juice 20/-");
            System.out.println("mojito 30/-");
            choice = sc.nextInt();
        } while(choice!=0);
        System.out.println("Invalid choice");


    }

    
}
