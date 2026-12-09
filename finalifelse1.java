import java.util.Scanner;
public class finalifelse1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your purchase amount");
        long puramount = sc.nextLong();
        sc.nextLine();
        System.out.print("enter a you membership type (premimum/regular)");
        String type = sc.nextLine();
        if(puramount>=5000){
            if("premimum".equals(type)){
                System.out.println("your discount percentage is 20%");
                double dis = 5000*20/100;
                double per = dis - puramount;
                System.out.println(per);
            }
            else{
                double disre = 5000*10/100;
                double finalre = disre - puramount;
                System.out.println(finalre);
            }
        }
        else{
            if(puramount>=2000){
                System.out.println("you discount is 5%");
                double dis200 = 2000*5/100;
                double findis = dis200 - puramount;
                System.out.println(findis);
            }
        }
        
        
    }
    
}
