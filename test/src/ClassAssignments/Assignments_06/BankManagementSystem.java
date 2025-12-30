package ClassAssignments.Assignments_06;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class BankManagementSystem {
    public static void main(String[] args) {
        Map<Integer,String>userDB = new HashMap<>();
        userDB.put(1,"John");
        userDB.put(2,null);
        userDB.put(null,"varun");
        userDB.put(null,null);
        System.out.println(userDB.get(null));
        System.out.println(userDB.get(2));
        Set<Integer>set = new HashSet<>();
        set.add(1);
        set.add(null);
        set.add(null);
        System.out.println(set.size());
    }
}
