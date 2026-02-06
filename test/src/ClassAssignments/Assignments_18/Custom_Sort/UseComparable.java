package ClassAssignments.Assignments_18.Custom_Sort;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

class Student implements Comparable<Student>{
    private int age;
    private String name;
    private int roll_No;

    public Student() {
    }

    public Student(int age, String name, int roll_No) {
        this.age = age;
        this.name = name;
        this.roll_No = roll_No;
    }

    public int compareTo(Student t){
        return -this.age+t.age;
    }
    @Override
    public String toString() {
        return "age:" + age +
                ", name:" + name  +
                ", roll_No:" + roll_No ;
    }
}
public class UseComparable {
    public static void main(String[] args) {
        List<Student> al = List.of(
                new Student(28,"John",56),
                new Student(35,"Paul",68),
                new Student(66,"Tony",69),
                new Student(26,"Del",49)
        );
        al = new ArrayList<Student>(al);

        System.out.println();
//        Collections.sort(al);
//        Iterator<Student> i = al.listIterator();
//        while (i.hasNext()){
//            System.out.println(i.next());
//        }
    }
}
