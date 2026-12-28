import java.util.Scanner;
public class qe5 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5]; 
        for(int i =0;i<5;i++){
            arr[i]=sc.nextInt();
        }
        int sea = sc.nextInt();
        System.out.println(sea);
        for(int i =0;i<5;i++){
            if(sea==arr[i]){
                System.out.println("its found");
                break;
            }
        }


    }
    
}
