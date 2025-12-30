package ClassAssignments.Assignments_08.com.company.department;

import ClassAssignments.Assignments_08.com.company.employee.Employee;

public class Manger extends Employee {
    public Manger(int empId, int salary, String deptName, String empPassword) {
        super(empId, salary, deptName, empPassword);
    }

    void accessEmployeeData(){
        System.out.println("Id : "+this.empId);
//        System.out.println("Name : "+this.deptName);  default cannot access in other package
        System.out.println("Salary : "+this.salary);
//        System.out.println("Password : "+this.empPassword); this is private
    }

    public static void main(String[] args) {
        Manger m = new Manger(1,5000,"IT","John");
        m.accessEmployeeData();
        m.showEmpDetails();
    }
}
