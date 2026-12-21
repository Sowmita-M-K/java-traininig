//cant change the value because the private key is used. only acess with methods
public class student {
    private int marks =90;
    public void displayMarks(){
        System.out.println("student marks:"+marks);
    }
    


    public static void main(String args[]){
        student s1 = new student();
        s1.displayMarks();
    }
}
