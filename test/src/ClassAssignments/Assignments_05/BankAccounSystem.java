package ClassAssignments.Assignments_05;

import java.util.HashMap;
import java.util.Map;

public class BankAccounSystem {
    public static void main(String[] args) {
        Map<Integer,String>customerDB = new HashMap<>();
        customerDB.put(1,"John");
        customerDB.put(2,"Paul");
        customerDB.put(3,"sponch");
        for(int key : customerDB.keySet()){
            System.out.println("Name : "+customerDB.get(key)+"\nAccount No. : "+key+"\n");
        }
        for (Map.Entry<Integer, String> entry :
                customerDB.entrySet())
            System.out.println();
    }
}
