package ClassAssignments.Assignments_01;

import java.util.Scanner;

public class AuthenticateUser {


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
       String []passwords ={"pass","Nopass","john","Amir"};
       String[]users = {"user1","user2","user3","user4"};

        System.out.println("Enter username : ");
        String username = sc.next();
        System.out.println("Enter passoword : ");
        String password = sc.next();
        boolean status = false;
        for(int i =0;i< users.length;i++ ){
            if(users[i].equals(username) && passwords[i].equals(password)){
                System.out.println("You are verified ...!");
                status = true;
                break;
            }
        }

        if(!status) System.out.println("Authentication failed ...!");
    }
}
