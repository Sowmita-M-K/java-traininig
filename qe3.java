import java.util.Scanner;
public class qe3 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        for(int i=0;i<5;i++){
            arr[i]= sc.nextInt();
        }
        int lar = arr[0];
        for(int i =0;i<5;i++){
            if(arr[i]>lar){
                lar = arr[i];
            }
        }
        System.out.println("largest number is"+lar);
    }
    
}
