package ClassAssignments.Assignments_05;

import java.util.HashSet;
import java.util.Set;

public class RegistrationSystem {
    public static void main(String[] args) {
        Set<String> emails = new HashSet<>();
        emails.add("user1@gmail.com");
        emails.add("user2@gmail.com");
        emails.add("user1@gmail.com"); // duplicate
        System.out.println("Registered Emails:");
        for (String email : emails) {
            System.out.println(email);
        }
    }
}
