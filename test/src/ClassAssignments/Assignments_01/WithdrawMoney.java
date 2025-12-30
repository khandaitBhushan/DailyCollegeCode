package ClassAssignments.Assignments_01;


import java.util.Scanner;

public class WithdrawMoney {
    static double balence=5000;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter withdraw ammount : ");
        double amount = sc.nextDouble();
        if(amount<=balence)
        {
            System.out.println(amount +" is withdraw successfully!");
            balence-=amount;
        }else System.out.println("Insufficient balance !");
sc.close();
    }
}
