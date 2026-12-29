import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Patient p1 = new Patient();
        p1.setName("Aliya Nur");
        p1.setAge(29);
        p1.setDiagnosis("Flu");
        p1.addCharge(5000);

        Patient p2 = new Patient("Timur Serik", 41, "Hypertension", 4000);
        Patient p3 = new Patient("Dana Omar", 19, "Fracture", 12000);

        Doctor d1 = new Doctor();
        d1.setName("Dr. Nurlan");
        d1.setAge(38);
        d1.setSpecialization("Therapist");
        d1.setSalary(450000);

        Doctor d2 = new Doctor("Dr. Amina", 34, "Cardiologist", 600000);
        Doctor d3 = new Doctor("Dr. Arman", 45, "Surgeon", 750000);

        Patient[] patients = {p1, p2, p3};
        Doctor[] doctors = {d1, d2, d3};
        Person[] people = {p1, p2, p3, d1, d2, d3};

        Department dep1 = new Department("Therapy", new Doctor[]{d1});
        Department dep2 = new Department("Surgery & Cardiology", new Doctor[]{d2, d3});
        Department[] departments = {dep1, dep2};

        Appointment a1 = new Appointment(p1, d1, "2026-12-30", "10:00", "101");
        Appointment a2 = new Appointment(p2, d2, "2026-12-30", "11:30", "204");
        Appointment a3 = new Appointment(p3, d3, "2026-12-31", "09:15", "305");
        Appointment[] appointments = {a1, a2, a3};

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== Hospital Management System ===");
            System.out.println("1 - Display all patients");
            System.out.println("2 - Display all doctors");
            System.out.println("3 - Display departments and their doctors");
            System.out.println("4 - Display appointments and their details");
            System.out.println("5 - Find a person by ID");
            System.out.println("6 - Add a patient charge");
            System.out.println("7 - Pay a patient bill");
            System.out.println("8 - Update a doctor's specialization");
            System.out.println("9 - Polymorphism demo (Person array)");
            System.out.println("0 - Exit");
            System.out.print("Choose an option: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Error: Please enter a valid integer.");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    for (Patient p : patients) {
                        p.displayInfo();
                    }
                }
                case 2 -> {
                    for (Doctor d : doctors) {
                        d.displayInfo();
                    }
                }
                case 3 -> {
                    for (Department dep : departments) {
                        dep.displayDepartmentInfo();
                    }
                }
                case 4 -> {
                    for (Appointment a : appointments) {
                        a.displayAppointment();
                        System.out.println();
                    }
                }
                case 5 -> {
                    int id = readInt(scanner, "Enter person ID: ");
                    Person found = findPersonById(people, id);
                    if (found != null) {
                        found.displayInfo();
                    } else {
                        System.out.println("Error: Person with ID " + id + " not found.");
                    }
                }
                case 6 -> {
                    int id = readInt(scanner, "Enter patient ID: ");
                    Patient patient = findPatientById(patients, id);
                    if (patient == null) {
                        System.out.println("Error: Patient with ID " + id + " not found.");
                        break;
                    }
                    double amount = readDouble(scanner, "Enter charge amount: ");
                    if (patient.addCharge(amount)) {
                        System.out.println("Success! New balance: " + patient.getOutstandingBalance());
                    } else {
                        System.out.println("Error: Invalid charge amount.");
                    }
                }
                case 7 -> {
                    int id = readInt(scanner, "Enter patient ID: ");
                    Patient patient = findPatientById(patients, id);
                    if (patient == null) {
                        System.out.println("Error: Patient with ID " + id + " not found.");
                        break;
                    }
                    double amount = readDouble(scanner, "Enter payment amount: ");
                    if (patient.payBill(amount)) {
                        System.out.println("Success! New balance: " + patient.getOutstandingBalance());
                    } else {
                        System.out.println("Error: Payment rejected (invalid amount or exceeds balance).");
                    }
                }
                case 8 -> {
                    int id = readInt(scanner, "Enter doctor ID: ");
                    Doctor doctor = findDoctorById(doctors, id);
                    if (doctor == null) {
                        System.out.println("Error: Doctor with ID " + id + " not found.");
                        break;
                    }
                    System.out.print("Enter new specialization: ");
                    String newSpec = scanner.nextLine();
                    if (doctor.setSpecialization(newSpec)) {
                        System.out.println("Success! Specialization updated.");
                    } else {
                        System.out.println("Error: Specialization cannot be blank.");
                    }
                }
                case 9 -> {
                    for (Person person : people) {
                        person.displayInfo();
                    }
                }
                case 0 -> {
                    System.out.println("Exiting...");
                    running = false;
                }
                default -> System.out.println("Error: Unknown menu option.");
            }
        }
        scanner.close();
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            }
            System.out.println("Error: Invalid integer.");
            scanner.next();
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();
                scanner.nextLine();
                return value;
            }
            System.out.println("Error: Invalid number.");
            scanner.next();
        }
    }

    private static Person findPersonById(Person[] people, int id) {
        for (Person p : people) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private static Patient findPatientById(Patient[] patients, int id) {
        for (Patient p : patients) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private static Doctor findDoctorById(Doctor[] doctors, int id) {
        for (Doctor d : doctors) {
            if (d.getId() == id) {
                return d;
            }
        }
        return null;
    }
}