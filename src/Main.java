import java.util.Scanner;

public class Main {

    static Patient[] patients = {
            new Patient("Alex Morgan", 34, "Flu", 5000),
            new Patient("Dana Smith", 27, "Check-up", 1200),
            new Patient("Sam Lee", 45, "Back pain", 0)
    };

    static Doctor[] doctors = {
            new Doctor("Anna White", 42, "Cardiology", 850000),
            new Doctor("Mark Green", 38, "Neurology", 780000),
            new Doctor("Sara Brown", 51, "Therapy", 900000)
    };

    static Department[] departments = {
            new Department("Cardiology",
                    new Doctor[]{doctors[0]}),

            new Department("General Medicine",
                    new Doctor[]{doctors[1], doctors[2]})
    };

    static Appointment[] appointments = {
            new Appointment(patients[0], doctors[0],
                    "2026-12-30", "10:00", "101"),

            new Appointment(patients[1], doctors[2],
                    "2026-12-30", "11:30", "202"),

            new Appointment(patients[2], doctors[1],
                    "2026-12-31", "09:15", "305")
    };

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        demonstratePolymorphism();

        int choice;

        do {
            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Display all patients");
            System.out.println("2. Display all doctors");
            System.out.println("3. Display departments");
            System.out.println("4. Display appointments");
            System.out.println("5. Find person by ID");
            System.out.println("6. Add patient charge");
            System.out.println("7. Pay patient bill");
            System.out.println("8. Update doctor specialization");
            System.out.println("0. Exit");

            choice = readInt(scanner, "Choose option: ");

            switch (choice) {
                case 1:
                    displayPatients();
                    break;

                case 2:
                    displayDoctors();
                    break;

                case 3:
                    displayDepartments();
                    break;

                case 4:
                    displayAppointments();
                    break;

                case 5:
                    findPerson(scanner);
                    break;

                case 6:
                    changeBalance(scanner, true);
                    break;

                case 7:
                    changeBalance(scanner, false);
                    break;

                case 8:
                    updateSpecialization(scanner);
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option!");
            }

        } while (choice != 0);

        scanner.close();
    }

    static int readInt(Scanner scanner, String message) {
        System.out.print(message);

        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Enter a valid integer: ");
        }

        int value = scanner.nextInt();
        scanner.nextLine();

        return value;
    }

    static double readDouble(Scanner scanner, String message) {
        System.out.print(message);

        while (!scanner.hasNextDouble()) {
            scanner.next();
            System.out.print("Enter a valid number: ");
        }

        double value = scanner.nextDouble();
        scanner.nextLine();

        return value;
    }

    static void displayPatients() {
        for (Patient patient : patients) {
            patient.displayInfo();
            System.out.println("----------------");
        }
    }

    static void displayDoctors() {
        for (Doctor doctor : doctors) {
            doctor.displayInfo();
            System.out.println("----------------");
        }
    }

    static void displayDepartments() {
        for (Department department : departments) {
            department.displayInfo();
        }
    }

    static void displayAppointments() {
        for (Appointment appointment : appointments) {
            appointment.displayInfo();
        }
    }

    static Person findById(int id) {
        for (Patient patient : patients) {
            if (patient.getId() == id) {
                return patient;
            }
        }

        for (Doctor doctor : doctors) {
            if (doctor.getId() == id) {
                return doctor;
            }
        }

        return null;
    }

    static Patient findPatientById(int id) {
        for (Patient patient : patients) {
            if (patient.getId() == id) {
                return patient;
            }
        }

        return null;
    }

    static void findPerson(Scanner scanner) {
        int id = readInt(scanner, "Enter person ID: ");

        Person person = findById(id);

        if (person != null) {
            person.displayInfo();
        } else {
            System.out.println("Person not found!");
        }
    }

    static void changeBalance(Scanner scanner, boolean charge) {
        int id = readInt(scanner, "Enter patient ID: ");

        Patient patient = findPatientById(id);

        if (patient == null) {
            System.out.println("Patient not found!");
            return;
        }

        double amount = readDouble(scanner, "Enter amount: ");

        boolean success;

        if (charge) {
            success = patient.addCharge(amount);
        } else {
            success = patient.payBill(amount);
        }

        if (success) {
            System.out.println("Operation successful!");
            System.out.println("New balance: "
                    + patient.getOutstandingBalance());
        } else {
            System.out.println("Operation rejected!");
            System.out.println("Balance unchanged.");
        }
    }

    static void updateSpecialization(Scanner scanner) {
        int id = readInt(scanner, "Enter doctor ID: ");

        Person person = findById(id);

        if (person instanceof Doctor) {
            Doctor doctor = (Doctor) person;

            System.out.print("Enter new specialization: ");
            String specialization = scanner.nextLine();

            if (doctor.setSpecialization(specialization)) {
                System.out.println("Specialization updated!");
            } else {
                System.out.println("Invalid specialization!");
            }

        } else {
            System.out.println("Doctor not found!");
        }
    }

    static void demonstratePolymorphism() {
        System.out.println("Polymorphism demonstration:");

        Person[] people = {
                patients[0],
                doctors[0]
        };

        for (Person person : people) {
            person.displayInfo();
        }

        System.out.println("\nToString demonstration:");
        System.out.println(patients[0].toString());

        System.out.println("\nDoctor code:");
        System.out.println(doctors[0].getDoctorCode());

        System.out.println("\nPackage-private helper demonstration:");
        System.out.println("Patient has unpaid balance: " + patients[0].hasBalance());
    }
}