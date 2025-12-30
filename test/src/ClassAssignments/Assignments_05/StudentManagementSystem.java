package ClassAssignments.Assignments_05;

import java.util.ArrayList;
import java.util.List;

class Student {
    int id;
    String name;
    double marks;
    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
    void display() {
        System.out.println(id + " " + name + " " + marks);
    }
}

public class StudentManagementSystem {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student(101, "Rahul", 85.5));
        students.add(new Student(102, "Ayesha", 92.0));
        students.add(new Student(103, "Amit", 78.4));
        for (Student s : students) {
            s.display();
        }
    }
}
