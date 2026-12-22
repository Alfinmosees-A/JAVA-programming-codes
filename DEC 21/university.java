abstract class Employee {
    final int id;
    final String name;
    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
    abstract double calculateSalary();
    void displayDetails() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + calculateSalary());
    }
}
class TeachingStaff extends Employee {
    TeachingStaff(int id, String name) {
        super(id, name);
    }
    double calculateSalary() {
        return 50000;
    }
}
class AdministrativeStaff extends Employee {
    AdministrativeStaff(int id, String name) {
        super(id, name);
    }
    double calculateSalary() {
        return 30000;
    }
}
public class university {
    public static void main(String[] args) {
        Employee teacher = new TeachingStaff(101, "Anita");
        Employee admin = new AdministrativeStaff(102, "Ravi");
        teacher.displayDetails();
        System.out.println();
        admin.displayDetails();
    }
}