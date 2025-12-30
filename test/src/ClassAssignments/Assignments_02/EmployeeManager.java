package ClassAssignments.Assignments_02;

class Employee {
    private int empId;
    private String name;
    private String company;
    private double salary;

    public Employee(){

    }
    protected Employee(int empId, String name, String company, double salary){
        this.company = company;
        this.empId = empId;
        this.name = name;
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "empId=" + empId +"\n"+
                " name= " + name  +"\n"+
                " company= " + company  +"\n"+
                " salary=" + salary+"\n";
    }
}
class Manager extends Employee {
    private String department;
    private int teamSize;
    private double bonus;

    public Manager() {
    }

    public Manager(String department, int teamSize, double bonus,int empId, String name, String company, double salary) {
        super(empId, name, company, salary);
        this.department = department;
        this.teamSize = teamSize;
        this.bonus = bonus;
    }

    @Override
    public String toString() {
        return super.toString()+ "department='" + department + "\n"+
               " teamSize=" + teamSize +"\n"+
               " bonus=" + bonus ;
    }

    public void printPaymentDetails(){
        System.out.println("Name : "+this.getName()+"\nSalary : "+this.getSalary()
                +"\nBonus : "+((this.bonus==0?"Not Applicable":this.bonus))
        +"\nTotal Salary : "+(this.bonus+this.getSalary())+"\n");
    }
}
public class EmployeeManager {
    public static void main(String[] args) {
        Manager jrManager = new Manager("Marketing",6,
                0.00,220100167,"John Deo",
                "TCS pvt",40000.00);
        Manager jrManager2 = new Manager("Sales",6,
                0.00,220100168,"Paul Deo",
                "TCS pvt",40000.00);
        Manager srManager = new Manager("Research & Development",2,
                15000.00,220100169,"John Deo",
                "TCS pvt",55000.00);
        jrManager.printPaymentDetails();
        jrManager2.printPaymentDetails();
        srManager.printPaymentDetails();
    }
}