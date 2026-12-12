import java.util.Scanner;
public class patterndiamondsum {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        //outer loop upper half
        for(int i = 1;i<=n;i++){
            //inner lopp left space
            for(int j = 1; j<=n-i;j++){
                System.out.print(" ");
            }
            // space after print star
            System.out.print("*");
            // middle space contidion
            if(i>1){
                //codition is true then  middle space 
                for(int j = 1; j<=2*i-3;j++){
                    System.out.print(" ");
                }
                //middle space after print star
                System.out.print("*");
            }
            // print the next line
            System.out.println();

        }
        // outer loop lower half
         
        for(int i = n-1;i>1;i--){
            //inner loop lower half left side space
            
            for(int j = 1; j<=n-i;j++){
                System.out.print(" ");
            }
            // then print star left side
            System.out.print("*");
            // midldle space condition of loweR half
            if(i>1){
                // middle space occur
                for(int j = 1; j<=2*i-3;j++){
                    System.out.print(" ");
                }
                //middle space occur then print star
                System.out.print("*");
            }
            //then next line
            System.out.println();

        }
    }
    
}
