package ClassAssignments.Assignments_08;

import java.util.List;

public class EmployeeSalaryAnalysis {
    public static void main(String[] args) {
        List<Integer>salaries = List.of(12000,35000,15000,45000);
        double totalSalary = salaries
                .stream()
                .filter(x->x>=30000)
                .map(x->x*1.10)
                .reduce(0.0,Double::sum);
        System.out.println(totalSalary);
    }
}
