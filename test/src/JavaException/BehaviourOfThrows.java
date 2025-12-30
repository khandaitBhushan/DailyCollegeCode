package JavaException;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class BehaviourOfThrows {
    public static void main(String[] args)throws ArithmeticException {
        unChecked();
//        checked();
    }

    private static void checked() throws FileNotFoundException {
        System.out.println("This is checked exception");
        FileReader fr = new FileReader("data.txt");
        System.out.println("checked exception terminated");
    }
    private static void unChecked(){
        System.out.println("This is UN checked exception");
        System.out.println(1/0);
        System.out.println("UN checked exception terminated");
    }
}
