class Employee {

    int empid = 12345;
    String name = "Sowmita";
    double salary = 1234.67;

    void displayEmployee() {
        System.out.println("Employee ID: " + empid);
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Salary: " + salary);
    }
}

class Developer extends Employee {

}

class Manager extends Employee {

}

public class Main {
    public static void main(String args[]) {

        Developer d = new Developer();
        Manager m = new Manager();

        System.out.println("Developer Details:");
        d.displayEmployee();

        System.out.println("\nManager Details:");
        m.displayEmployee();
    }
}