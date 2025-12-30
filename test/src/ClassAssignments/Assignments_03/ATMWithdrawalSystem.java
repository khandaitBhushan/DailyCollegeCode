package ClassAssignments.Assignments_03;

import java.util.Scanner;

public class ATMWithdrawalSystem {
    void withdraw(double balance,double amount){
        if(balance<amount){
            throw new RuntimeException("Insufficient balance...!");
        }
        else {
            balance -=amount;
            System.out.println("Amount withdraw successful");
        }
    }

    public static void main(String[] args) {
        ATMWithdrawalSystem person = new ATMWithdrawalSystem();
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("Enter amount:");
            person.withdraw(5000,sc.nextInt());
        }catch (RuntimeException e){
            System.out.println(e.getMessage());
        }finally {
            sc.close();
            System.out.println("Transaction Finished");
        }
    }
}
