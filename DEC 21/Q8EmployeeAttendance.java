abstract class Employee {
    String name;
    final String attendancePolicyCode;
    int presentDays, absentDays;
    Employee(String name, String policy) { this.name = name; attendancePolicyCode = policy; }
    void recordAttendance(int present, int absent) { presentDays = present; absentDays = absent; }
    abstract double calculateDeduction(double dailySalary);
    void generateReport(double dailySalary) {
        System.out.println(name + " | Policy: " + attendancePolicyCode + " | Present: " + presentDays + " | Absent: " + absentDays + " | Deduction: " + calculateDeduction(dailySalary));
    }
}
class PermanentEmployee extends Employee {
    PermanentEmployee(String name, String policy) { super(name, policy); }
    double calculateDeduction(double dailySalary) { return absentDays * dailySalary; }
}
class ContractEmployee extends Employee {
    ContractEmployee(String name, String policy) { super(name, policy); }
    double calculateDeduction(double dailySalary) { return absentDays * dailySalary * 1.1; }
}
public class Q8EmployeeAttendance {
    public static void main(String[] args) {
        Employee permanent = new PermanentEmployee("Kiran", "ATT-P1"); Employee contract = new ContractEmployee("Leela", "ATT-C1");
        permanent.recordAttendance(20, 2); contract.recordAttendance(18, 4);
        permanent.generateReport(1000); contract.generateReport(800);
    }
}
