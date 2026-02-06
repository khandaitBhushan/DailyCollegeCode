package ClassAssignments.Assignments_18.MapInterface;

import java.util.*;

class Student {
    private String name, phone_No;
    private int age, roll_No;

    public Student(String name, int age, int roll_No, String phone_No) {
        this.name = name;
        this.age = age;
        this.roll_No = roll_No;
        this.phone_No = phone_No;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getRoll_No() {
        return roll_No;
    }

    public void setRoll_No(int roll_No) {
        this.roll_No = roll_No;
    }

    public String getPhone_No() {
        return phone_No;
    }

    public void setPhone_No(String phone_No) {
        this.phone_No = phone_No;
    }

    @Override
    public String toString() {
        return "name: " + name +
                ", age: " + age +
                ", roll_No: " + roll_No +
                ", phone_No: " + phone_No;
    }
}

public class HashMapUse {
    public static void main(String[] args) {
        HashMap<Integer, Student> map = new HashMap<>();
        Student s1 = new Student("John", 28, 201, "9956745820");
        Student s2 = new Student("Paul", 29, 203, "995674582552");
        Student s3 = new Student("Tony", 26, 202, "99567458232");
        Student s4 = new Student("Delton", 27, 204, "99567458799");

        map.put(s1.getRoll_No(),s1);
        map.put(s2.getRoll_No(),s2);
        map.put(s3.getRoll_No(),s3);
        map.put(s4.getRoll_No(),s4);

        for(Map.Entry<Integer,Student> s : map.entrySet())
            System.out.println(s.getKey()+" : "+s.getValue());

        Collection<Student> col = map.values();
        System.out.println(col);
        for(Student t : map.values())
            System.out.println(t);
    }
}
