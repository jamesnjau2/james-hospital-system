import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Hospital {

    private String hospitalName;
    private List<Doctor> doctors = new ArrayList<>();
    private List<Nurse> nurses = new ArrayList<>();
    private List<Patient> patients = new ArrayList<>();

    private static final String FILE_PATH = "hospital_data.csv";

    public Hospital(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public void showHospitalName() {
        System.out.println("Welcome to " + hospitalName);
    }

    // --- Add methods ---
    public void addDoctor(Doctor d)  { doctors.add(d); }
    public void addNurse(Nurse n)    { nurses.add(n); }
    public void addPatient(Patient p){ patients.add(p); }

    // --- Display all ---
    public void displayAll() {
        System.out.println("\n--- Doctors ---");
        if (doctors.isEmpty()) System.out.println("  None.");
        else doctors.forEach(Doctor::displayInfo);

        System.out.println("--- Nurses ---");
        if (nurses.isEmpty()) System.out.println("  None.");
        else nurses.forEach(Nurse::displayInfo);

        System.out.println("--- Patients ---");
        if (patients.isEmpty()) System.out.println("  None.");
        else patients.forEach(Patient::displayInfo);
    }

    // --- Save to file ---
    public void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            writer.write("HOSPITAL," + hospitalName);
            writer.newLine();
            for (Doctor d : doctors)  { writer.write(d.toCSV()); writer.newLine(); }
            for (Nurse n : nurses)    { writer.write(n.toCSV()); writer.newLine(); }
            for (Patient p : patients){ writer.write(p.toCSV()); writer.newLine(); }
            System.out.println("Data saved to " + FILE_PATH);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // --- Load from file ---
    public void loadFromFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            System.out.println("No saved data found.");
            return;
        }
        doctors.clear(); nurses.clear(); patients.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                switch (parts[0]) {
                    case "HOSPITAL":
                        hospitalName = parts[1];
                        break;
                    case "DOCTOR":
                        doctors.add(new Doctor(parts[1], Integer.parseInt(parts[2]),
                                Double.parseDouble(parts[3]), parts[4]));
                        break;
                    case "NURSE":
                        nurses.add(new Nurse(parts[1], Integer.parseInt(parts[2]),
                                Double.parseDouble(parts[3])));
                        break;
                    case "PATIENT":
                        patients.add(new Patient(parts[1], Integer.parseInt(parts[2]), parts[3]));
                        break;
                }
            }
            System.out.println("Data loaded from " + FILE_PATH);
        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}
