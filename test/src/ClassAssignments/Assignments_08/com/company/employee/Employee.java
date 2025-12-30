package ClassAssignments.Assignments_08.com.company.employee;

public class Employee {
    public int empId;
    protected int salary;
    String deptName;
    private String empPassword;

    public Employee(int empId, int salary, String deptName, String empPassword) {
        this.empId = empId;
        this.salary = salary;
        this.deptName = deptName;
        this.empPassword = empPassword;
    }

    public void showEmpDetails(){
        System.out.println("Id : "+this.empId);
        System.out.println("Name : "+this.deptName);
        System.out.println("Salary : "+this.salary);
        System.out.println("Password : "+this.empPassword);
    }
}
