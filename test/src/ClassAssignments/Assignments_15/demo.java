package ClassAssignments.Assignments_15;

import java.util.ArrayList;
import java.util.List;

class a{
    int x =10;
    void dis(){
        System.out.println("parent"+x);
    }
}
public class demo extends a {
    int x = 20;
    {x =30;}
    void dis(){
        System.out.println(x);
    }

    public static void main(String[] args) {
        a b = new demo();
        
    }
}

