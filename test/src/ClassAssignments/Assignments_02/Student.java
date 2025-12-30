package ClassAssignments.Assignments_02;

import java.util.List;

public class Student {
    private int id;
    private String name;
    private List<Integer>marks ;

    public Student() {
    }

    public Student(int id, String name, List<Integer> marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Integer> getMarks() {
        return marks;
    }

    public void setMarks(List<Integer> marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "id=" + id +"\n"+
                "name=" + name + '\n' +
                "marks=" + marks.toString()+
                '\n';
    }

    public static void main(String[] args) {
        Student s1 = new Student(201,"John Deo",List.of(56,65,48,58,59));
        Student s2 = new Student(202,"Paul Deo",List.of(96,85,75,91,62));
        System.out.println(s1);
        System.out.println(s2);

    }
}
