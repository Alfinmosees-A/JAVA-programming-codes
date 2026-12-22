abstract class Patient {
    final int patientId;
    String name;
    Patient(int patientId, String name) { this.patientId = patientId; this.name = name; }
    abstract double calculateTreatmentCharge();
    void displayRecord() { System.out.println("Patient ID: " + patientId + ", Name: " + name + ", Treatment charge: " + calculateTreatmentCharge()); }
}
class Inpatient extends Patient {
    double dailyRate; int days;
    Inpatient(int id, String name, double dailyRate, int days) { super(id, name); this.dailyRate = dailyRate; this.days = days; }
    double calculateTreatmentCharge() { return dailyRate * days; }
}
class Outpatient extends Patient {
    double consultationFee;
    Outpatient(int id, String name, double fee) { super(id, name); consultationFee = fee; }
    double calculateTreatmentCharge() { return consultationFee; }
}
public class Q5HospitalPatients {
    public static void main(String[] args) {
        Patient inpatient = new Inpatient(301, "Meena", 2500, 4); Patient outpatient = new Outpatient(302, "Arun", 800);
        inpatient.displayRecord(); outpatient.displayRecord();
    }
}
