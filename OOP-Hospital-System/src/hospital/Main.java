import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter hospital name: ");
        String hospitalName = input.nextLine();
        Hospital hospital = new Hospital(hospitalName);
        hospital.showHospitalName();

        boolean running = true;
        while (running) {
            System.out.println("\n1. Add Doctor");
            System.out.println("2. Add Nurse");
            System.out.println("3. Add Patient");
            System.out.println("4. Display All");
            System.out.println("5. Save to File");
            System.out.println("6. Load from File");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            try {
                int choice = Integer.parseInt(input.nextLine().trim());
                switch (choice) {
                    case 1:
                        System.out.print("Doctor name: ");
                        String dName = input.nextLine();
                        System.out.print("Age: ");
                        int dAge = Integer.parseInt(input.nextLine().trim());
                        System.out.print("Salary: ");
                        double dSalary = Double.parseDouble(input.nextLine().trim());
                        System.out.print("Specialization: ");
                        String spec = input.nextLine();
                        hospital.addDoctor(new Doctor(dName, dAge, dSalary, spec));
                        System.out.println("Doctor added.");
                        break;

                    case 2:
                        System.out.print("Nurse name: ");
                        String nName = input.nextLine();
                        System.out.print("Age: ");
                        int nAge = Integer.parseInt(input.nextLine().trim());
                        System.out.print("Salary: ");
                        double nSalary = Double.parseDouble(input.nextLine().trim());
                        hospital.addNurse(new Nurse(nName, nAge, nSalary));
                        System.out.println("Nurse added.");
                        break;

                    case 3:
                        System.out.print("Patient name: ");
                        String pName = input.nextLine();
                        System.out.print("Age: ");
                        int pAge = Integer.parseInt(input.nextLine().trim());
                        System.out.print("Illness: ");
                        String illness = input.nextLine();
                        hospital.addPatient(new Patient(pName, pAge, illness));
                        System.out.println("Patient added.");
                        break;

                    case 4:
                        hospital.displayAll();
                        break;

                    case 5:
                        hospital.saveToFile();
                        break;

                    case 6:
                        hospital.loadFromFile();
                        break;

                    case 7:
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid option.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }

        input.close();
        System.out.println("Program finished.");
    }
}
