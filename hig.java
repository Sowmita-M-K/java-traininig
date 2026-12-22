import java.util.Scanner;

class Student {
    private int id;
    private String name;
    private int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int getMarks() {
        return marks;
    }

    public String getName() {
        return name;
    }

    public void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student[] s = new Student[3];

        for (int i = 0; i < 3; i++) {
            System.out.println("Enter ID:");
            int id = sc.nextInt();

            System.out.println("Enter Name:");
            String name = sc.next();

            System.out.println("Enter Marks:");
            int marks = sc.nextInt();

            s[i] = new Student(id, name, marks);
        }                                                                                  

        Student highest = s[0];

        for (int i = 1; i < 3; i++) {
            if (s[i].getMarks() > highest.getMarks()) {
                highest = s[i];
            }
        }

        System.out.println("Highest Mark Student: " + highest.getName());
        System.out.println("Highest Marks: " + highest.getMarks());

        sc.close();
    }
}