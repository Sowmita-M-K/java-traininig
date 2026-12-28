import java.util.Scanner;

class Employee {
    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double calculateSalary() {
        return baseSalary;
    }
}

class Manager extends Employee {
    public Manager(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double calculateSalary() {
        return baseSalary * 1.20;
    }
}

class Intern extends Employee {
    public Intern(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double calculateSalary() {
        return baseSalary * 0.50;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }

        int n = sc.nextInt();
        Employee[] staff = new Employee[n];

        for (int i = 0; i < n; i++) {
            char type = Character.toUpperCase(sc.next().charAt(0));
            String name = sc.next();
            double baseSalary = sc.nextDouble();

            if (type == 'M') {
                staff[i] = new Manager(name, baseSalary);
            } else if (type == 'I') {
                staff[i] = new Intern(name, baseSalary);
            } else {
                staff[i] = new Employee(name, baseSalary);
            }
        }

        double totalPayroll = 0.0;

        for (int i = 0; i < n; i++) {
            double salary = staff[i].calculateSalary();
            totalPayroll += salary;
            System.out.printf("%s %.2f%n", staff[i].name, salary);
        }

        System.out.printf("total %.2f%n", totalPayroll);
        sc.close();
    }
}
