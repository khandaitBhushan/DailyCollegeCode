package ClassAssignments.Assignments_08;

import java.util.List;

public class StudentMarksProcessing {
    public static void main(String[] args) {
        List<Integer>marks = List.of(42,30,59,49,52,28);

        int sum = marks.stream()
                .filter(x->(x>=40))
                .map(x->x+5)
                .reduce(0,Integer::sum);
        System.out.println("sum : "+sum);
    }
}
