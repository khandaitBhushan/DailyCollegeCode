package ClassAssignments.Assignments_01;

import java.util.Scanner;

public class CalculateUnits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter units : ");
        int units = sc.nextInt();
        if(units<=100) {
            System.out.println("your bill is : "+(units*3));
        }
        else {
            if(units<=200){
                System.out.println("your bill is for first 100 unit is : "+(100*3));
                System.out.println("you bill for rest : "+(units-100)*5);
            }
            else{
                System.out.println("your bill is for first 100 unit is : "+(100*3));
                System.out.println("you bill for 200 : "+(100)*5);
                System.out.println("for rest : "+(units-200)*7);
            }
        }

        sc.close();
    }
}
