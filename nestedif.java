import java.util.Scanner;
public class nestedif {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a current cgpa");
        double cgpa = sc.nextDouble();
        System.out.println("firstgraduation, true/false");
        boolean firstgraduation = sc.nextBoolean();
        if(cgpa>=8.5){
            if(firstgraduation == true){
                System.out.println("your scholarship is claimed, congragulation");

            }
            else{
                System.out.println("you not first graduation so not claimed , sorry try another shorship");
            }
        }
        else{
            System.out.println("try get a good marks , constration in studies. not clamid sholarship");
        }

    }
    
}
