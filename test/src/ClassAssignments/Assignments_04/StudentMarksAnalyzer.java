package ClassAssignments.Assignments_04;

class Student{
    String name;
    int[]marks;

    public Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    void analysis(){
       int total = 0;
       for(int i : marks)
           total+=i;
       System.out.println("Name : "+this.name);
       System.out.println("Total : "+total);
       System.out.println("Average : "+(total/ marks.length));
       System.out.println("Result : "+((total/marks.length)>=40?"Pass":"Failed"));
    }
}
public class StudentMarksAnalyzer {
    public static void main(String[] args) {
        Student Ayesha = new Student("Ayesha",new int[]{1,2,3,4,5});
        Ayesha.analysis();
    }
}
