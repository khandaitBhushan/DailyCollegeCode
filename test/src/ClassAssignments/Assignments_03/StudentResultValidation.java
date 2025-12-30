package ClassAssignments.Assignments_03;

import java.util.Scanner;

public class StudentResultValidation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Marks : ");
        try {
            int mark = sc.nextInt();
            if (mark < 0 || mark > 100) {
                throw new IllegalArgumentException("Invalid Marks");
            }
            else{
                System.out.println(mark>45?("Pass"):("failed"));
            }
        }
        catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        finally {
            sc.close();
        }
    }
}
