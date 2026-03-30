public class Patient extends Person {

    private String illness;

    public Patient(String name, int age, String illness) {
        super(name, age);
        this.illness = illness;
    }

    public String getIllness() {
        return illness;
    }

    @Override
    public void displayInfo() {
        System.out.println("Patient: " + getName() +
                ", Age: " + getAge() +
                ", Illness: " + illness);
    }

    /** CSV format: PATIENT,name,age,illness */
    public String toCSV() {
        return "PATIENT," + getName() + "," + getAge() + "," + illness;
    }
}