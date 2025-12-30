package ClassAssignments.Assignments_03;
class Employee{
    protected static String companyName = "TCS";
    protected final int empId;
    protected String name;
    protected double salary;

    public Employee(int empId, String name, double salary) {
        this.empId = empId;
        this.name = name;
        this.salary = salary;
    }
}
class Manager extends Employee{
    private String department;

    public Manager(int empId, String name, double salary, String department) {
        super(empId, name, salary);
        this.department = department;
    }

    void showDetails(){
        System.out.println("Company: "+Employee.companyName+"\n" +
                "Id: "+this.empId+"\n" +
                "Name: "+this.name+"\n" +
                "Salary: "+this.salary+"\n" +
                "Department: "+this.department);
    }
}
public class TestEmployee {
    public static void main(String[] args) {
        Manager manager = new Manager(201,"Sponch Bob",50000.00,"Sales");
        Manager manager2 = new Manager(202,"Squre Bob",45000.00,"IT");
        manager2.showDetails();
        System.out.println();
        manager.showDetails();
    }
}
