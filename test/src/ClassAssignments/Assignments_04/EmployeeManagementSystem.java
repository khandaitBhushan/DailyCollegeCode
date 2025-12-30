package ClassAssignments.Assignments_04;
abstract class Employee{
    protected int id;
    protected String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
    abstract void calculateSalary();
}
class FullTimeEmployee extends Employee{
    double salary ;

    public FullTimeEmployee(int id, String name,double salary) {
        super(id, name);
        this.salary = salary;
    }

    @Override
    void calculateSalary() {
        System.out.println("Name : "+this.name+"\nSalary : "+this.salary);
    }
}
class PartTimeEmployee extends Employee{
    double salary;

    public PartTimeEmployee(int id, String name,double salary) {
        super(id, name);
        this.salary = salary;
    }

    @Override
    void calculateSalary() {
        System.out.println("Name : "+this.name+"\nSalary : "+this.salary);
    }
}
public class EmployeeManagementSystem {
    public static void main(String[] args) {
        Employee[] empArr = new Employee[2];
        empArr[0]=new FullTimeEmployee(1,"John",4500.00);
        empArr[1]=new PartTimeEmployee(2,"Paul",2500.00);
        empArr[0].calculateSalary();
        empArr[1].calculateSalary();
    }
}
