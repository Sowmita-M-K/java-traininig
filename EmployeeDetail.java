public class EmployeeDetail {

    String name;
    int age;
    int salary;

    // Parameterized Constructor
    EmployeeDetail(String name, int age, int salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    // Display Method
    void display() {
        System.out.println("Employee name: " + name);
        System.out.println("Employee age: " + age);
        System.out.println("Employee salary: " + salary);
        System.out.println();
    }

    public static void main(String[] args) {

        EmployeeDetail emp1 = new EmployeeDetail("Anu", 20, 456867);
        EmployeeDetail emp2 = new EmployeeDetail("Bala", 20, 748547);

        emp1.display();
        emp2.display();
    }
}