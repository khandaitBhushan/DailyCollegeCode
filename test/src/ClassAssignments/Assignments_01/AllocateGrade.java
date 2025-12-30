package ClassAssignments.Assignments_01;

import java.util.Scanner;

public class AllocateGrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks (0-100): ");
        int marks = sc.nextInt();

        if(marks>=90) System.out.println("Grade A");
        else if(marks>=75) System.out.println("Grade B");
        else if(marks>=60) System.out.println("Grade C");
        else System.out.println("Failed ");
        sc.close();
    }
}
