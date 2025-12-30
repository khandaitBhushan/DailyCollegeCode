package ClassAssignments.Assignments_09;

import java.io.*;

class Employee implements Serializable{
    int id;
    String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
public class EmployeeObjectStorage {
    public static void main(String[] args)throws Exception {
        Employee emp = new Employee(1,"John");
        Employee emp2 = new Employee(2,"Paul");
        ObjectOutputStream outputStream=
                new ObjectOutputStream(new FileOutputStream("emp.ser"));

        outputStream.writeObject(emp);
        outputStream.writeObject(emp2);
        outputStream.close();

        ObjectInputStream inputStream =
                new ObjectInputStream(new FileInputStream("emp.ser"));
        emp2 = (Employee) inputStream.readObject();
        emp = (Employee) inputStream.readObject();
        inputStream.close();
        System.out.println(emp);
        System.out.println(emp2);
    }
}
