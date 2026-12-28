
import java.util.Scanner;

// Custom Exception
class InvalidMarksException extends Exception {
    InvalidMarksException(String message) {
        super(message);
    }
}

public class StudentMarks {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student marks: ");
        int marks = sc.nextInt();

        try {
            if (marks < 0 || marks > 100) {
                throw new InvalidMarksException("Invalid Marks!");
            }

            if (marks >= 40) {
                System.out.println("Student Passed");
            } else {
                System.out.println("Student Failed");
            }

        } catch (InvalidMarksException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
