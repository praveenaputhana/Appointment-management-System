import java.util.ArrayList;
import java.util.Scanner;

class Appointment {
    String patientName;
    String guardianName;
    int age;
    String gender;
    String department;
    String doctor;
    String date;
    String time;
    String payment;

    Appointment(String patientName, String guardianName, int age,
                String gender, String department, String doctor,
                String date, String time, String payment) {

        this.patientName = patientName;
        this.guardianName = guardianName;
        this.age = age;
        this.gender = gender;
        this.department = department;
        this.doctor = doctor;
        this.date = date;
        this.time = time;
        this.payment = payment;
    }

    void display() {
        System.out.println("-------------------------------------");
        System.out.println("Patient Name : " + patientName);
        System.out.println("Guardian Name: " + guardianName);
        System.out.println("Age          : " + age);
        System.out.println("Gender       : " + gender);
        System.out.println("Department   : " + department);
        System.out.println("Doctor       : " + doctor);
        System.out.println("Date         : " + date);
        System.out.println("Time         : " + time);
        System.out.println("Payment      : " + payment);
        System.out.println("-------------------------------------");
    }
}

public class HospitalManagementSystem {

    static ArrayList<Appointment> appointments = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== Hospital Appointment System =====");
            System.out.println("1. Book Appointment");
            System.out.println("2. View Appointments");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    bookAppointment();
                    break;
                case 2:
                    viewAppointments();
                    break;
                case 3:
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 3);
    }

    static void bookAppointment() {

        System.out.print("Enter Patient Name: ");
        String patientName = sc.nextLine();

        System.out.print("Enter Guardian Name: ");
        String guardianName = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Gender: ");
        String gender = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Doctor Name: ");
        String doctor = sc.nextLine();

        System.out.print("Enter Date (dd-mm-yyyy): ");
        String date = sc.nextLine();

        System.out.print("Enter Time: ");
        String time = sc.nextLine();

        System.out.print("Enter Payment Method: ");
        String payment = sc.nextLine();

        Appointment ap = new Appointment(patientName, guardianName, age,
                gender, department, doctor, date, time, payment);

        appointments.add(ap);

        System.out.println("Appointment Booked Successfully!");
    }

    static void viewAppointments() {

        if (appointments.isEmpty()) {
            System.out.println("No Appointments Found!");
        } else {
            for (Appointment ap : appointments) {
                ap.display();
            }
        }
    }
}