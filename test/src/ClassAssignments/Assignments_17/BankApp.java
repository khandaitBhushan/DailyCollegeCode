package ClassAssignments.Assignments_17;

import java.util.Scanner;

public class BankApp {
    public static void main(String[] args) {
        Bank b=new Bank();
        b.banking();
    }
}
class Bank{
    void banking(){
        System.out.println("Bank connection established");
        ATM card=new ATM();
       try{
           card.transaction();
       } catch (Exception e) {
           System.out.println("Your amount will be refund with in 24 hours");
       }
        System.out.println("Bank connection ended");
    }
}
class ATM{
    void transaction(){
        System.out.println("ATM connection established");
        Scanner input=new Scanner(System.in);
        System.out.println("Please enter no.");
        int a = input.nextInt();
        System.out.println("Enter second no.");
        int b=input.nextInt();
        try{
            int c=a/b;
            System.out.println(c);
        } catch (Exception e) {
            System.out.println("Ecxxeption handled bt atm");
        }
        System.out.println("ATM connection Terminated");
        input.close();

    }
}
