package ClassAssignments.Assignments_09;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class FileCopyApplication {
    public static void main(String[] args)throws Exception {
        FileOutputStream fos = new FileOutputStream("b1.pdf");
        FileInputStream fis = new FileInputStream("C:\\Users\\bhush\\OneDrive\\Pictures\\Bhushan resume.pdf");

        int data = fis.read();
        while (data>=0){
            fos.write(data);
            data = fis.read();
        }
        fis.close();
        fos.close();
        System.out.println("✅ Process completed....!");
    }
}
