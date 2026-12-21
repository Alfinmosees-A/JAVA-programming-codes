class Employee
{
    int id=101;
    String name="Anand";
    double basic=30000;

    protected double calculateSalary()
    {
        return basic;
    }
}
class PermanentEmployee extends Employee
{
    public double calculateSalary()
    {
        return basic+(basic*20/100)+(basic*10/100);
    }
}
class ContractEmployee extends Employee
{
    int days=24;
    double wage=1000;

    protected double calculateSalary()
    {
        return days*wage;
    }
}
class Intern extends Employee
{
    protected double calculateSalary()
    {
        return 12000;
    }
}

class EmployeeManagement
{
    public static void main(String[]args)
    {
        Employee obj= new PermanentEmployee();
        System.out.println(obj.id+" "+obj.name);
        System.out.println("Permanent salary: "+obj.calculateSalary());

        obj= new ContractEmployee();
        obj.id=102;
        obj.name="Ravi";
        System.out.println(obj.id+" "+obj.name);
        System.out.println("Contract salary: "+obj.calculateSalary());

        obj= new Intern();
        obj.id=103;
        obj.name="Priya";
        System.out.println(obj.id+" "+obj.name);
        System.out.println("Intern salary: "+obj.calculateSalary());
    }
}