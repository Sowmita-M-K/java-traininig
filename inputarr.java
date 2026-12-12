
import java.util.Scanner;
public class inputarr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a size number");
        int n = sc.nextInt();
        int[] number = new int[n];
        System.out.println("enter a size "+n);
        System.out.println("enter a " +n+ " numbers");
        for(int i = 0;i<n;i++){

            number[i] = sc.nextInt();
        }
        System.out.println("enter a array numbers");
        for(int i =0;i<number.length;i++){
            System.out.println(number[i]);
        }

    }}
    

