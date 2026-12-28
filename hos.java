import java.util.Scanner;

class Patient {
    private int patientId;
    private String name;
    private int age;
    private String disease;

    Patient(int patientId, String name, int age, String disease) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.disease = disease;
    }

    public int getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getDisease() {
        return disease;
    }

    public void displayPatient() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Disease: " + disease);
    }
}

class Doctor {
    private int doctorId;
    private String name;
    private String specialization;
    private double consultationFee;

    Doctor(int doctorId, String name, String specialization, double consultationFee) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void displayDoctor() {
        System.out.println("Doctor ID: " + doctorId);
        System.out.println("Doctor Name: " + name);
        System.out.println("Specialization: " + specialization);
        System.out.println("Consultation Fee: " + consultationFee);
    }
}

class Hospital {
    private double roomCharge;
    private double medicineCharge;

    Hospital(double roomCharge, double medicineCharge) {
        this.roomCharge = roomCharge;
        this.medicineCharge = medicineCharge;
    }

    private double calculateBill(double consultationFee) {
        return roomCharge + medicineCharge + consultationFee;
    }

    public void displayBill(double consultationFee) {
        System.out.println("Room Charge: " + roomCharge);
        System.out.println("Medicine Charge: " + medicineCharge);
        System.out.println("Consultation Fee: " + consultationFee);
        System.out.println("Total Bill: " + calculateBill(consultationFee));
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Patient ID:");
        int pid = sc.nextInt();

        System.out.println("Enter Patient Name:");
        String pname = sc.next();

        System.out.println("Enter Patient Age:");
        int age = sc.nextInt();

        System.out.println("Enter Disease:");
        String disease = sc.next();

        Patient p = new Patient(pid, pname, age, disease);

        System.out.println("\nEnter Doctor ID:");
        int did = sc.nextInt();

        System.out.println("Enter Doctor Name:");
        String dname = sc.next();

        System.out.println("Enter Specialization:");
        String specialization = sc.next();

        System.out.println("Enter Consultation Fee:");
        double fee = sc.nextDouble();

        Doctor d = new Doctor(did, dname, specialization, fee);

        System.out.println("\nEnter Room Charge:");
        double room = sc.nextDouble();

        System.out.println("Enter Medicine Charge:");
        double medicine = sc.nextDouble();

        Hospital h = new Hospital(room, medicine);

        System.out.println("\n===== PATIENT DETAILS =====");
        p.displayPatient();

        System.out.println("\n===== DOCTOR DETAILS =====");
        d.displayDoctor();

        System.out.println("\n===== HOSPITAL BILL =====");
        h.displayBill(d.getConsultationFee());

        sc.close();
    }
}