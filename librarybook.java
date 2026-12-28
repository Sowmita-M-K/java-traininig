import java.util.*;
class BooksNotAvailableException extends Exception{
}
public class librarybook{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        
        try{
            int avaliable = 30;
            System.out.print("enter the qunatity number: ");
            int uwantbook = sc.nextInt();
            if(uwantbook<=0){
                throw new IllegalArgumentException();
            }
            else if(uwantbook>avaliable){
                throw new BooksNotAvailableException();
            }else{
                int remaining = avaliable-uwantbook;
                System.out.println("finally remaining books are: "+remaining);
            }

        }catch(IllegalArgumentException e){
            System.out.println("enter the invalid book quantity that is==>1to30");

        }catch(BooksNotAvailableException e){
            System.out.println("u enter the out of books number or quantity");
        }
    }
}