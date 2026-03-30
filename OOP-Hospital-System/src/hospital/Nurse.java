public class Nurse extends MedicalStaff {

    public Nurse(String name, int age, double salary) {
        super(name, age, salary);
    }

    @Override
    public double calculatePay() {
        return getSalary();
    }

    @Override
    public void displayInfo() {
        System.out.println("Nurse: " + getName() +
                ", Age: " + getAge() +
                ", Pay: " + calculatePay());
    }

    /** CSV format: NURSE,name,age,salary */
    public String toCSV() {
        return "NURSE," + getName() + "," + getAge() + "," + getSalary();
    }
}