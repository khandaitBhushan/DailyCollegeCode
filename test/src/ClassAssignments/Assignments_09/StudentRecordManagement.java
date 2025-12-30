package ClassAssignments.Assignments_09;

import java.io.*;
import java.util.Arrays;

class Student {
    int id;
    String name;
    int []marks;

    public Student(int id, String name, int[] marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", marks=" + Arrays.toString(marks) +
                '}';
    }
}
public class StudentRecordManagement {
    public static void main(String[] args)throws Exception {
        Student s1 = new Student(1,"John",new int[]{56,39,45,38,22});
        FileWriter writer = new FileWriter("student.txt");
        writer.write(s1.toString());

        writer.close();

        FileReader reader = new FileReader("student.txt");
        int ch = reader.read();
        while (ch>=0){
            System.out.print((char)ch);
            ch = reader.read();
        }
        reader.close();
    }
}
