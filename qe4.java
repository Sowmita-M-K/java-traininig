import java.util.Scanner;
public class qe4 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        for(int i =0;i<5;i++){
            arr[i]=sc.nextInt();
        }
        int even =0;
        int odd =0;
        for(int i =0; i<5;i++){
            if(arr[i]%2==0){
                even++;
            }
            else{
                odd++;
            }
        }
        System.out.println("even count is"+even);
        System.out.println("odd count is"+odd);
    }
    
}
