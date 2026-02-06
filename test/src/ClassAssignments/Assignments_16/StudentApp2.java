package ClassAssignments.Assignments_16;


class Human{
    String name;
    Heart heart;
    Brain brain;

    public Human(String name, Heart heart, Brain brain) {
        this.name = name;
        this.heart = heart;
        this.brain = brain;
    }
}
class Student2 extends Human {
    String collegeName;
    int rollNo;

    public Student2(String name, Heart heart, Brain brain, String collegeName, int rollNo) {
        super(name, heart, brain);
        this.collegeName = collegeName;
        this.rollNo = rollNo;
    }


    void hasBike(Bike b) {
        System.out.println("Bike name : " + b.name);
        System.out.println("Bike price : " + b.price);
    }

    void hasBook(Book b) {
        System.out.println("Book name : " + b.name);
        System.out.println("book price : " + b.price);
    }

    void display() {
        System.out.println("Student name : " + this.name);
        System.out.println("College Name : " + this.collegeName);
        System.out.println("Roll No : " + this.rollNo);
        System.out.println("Brain job : " + this.brain.job);
        System.out.println("Brain weight : " + this.brain.weight);
        System.out.println("Heart job : " + this.heart.job);
        System.out.println("Heart weight : " + this.heart.weight);
    }
}
public class StudentApp2 {
    public static void main(String[] args) {
        Book b = new Book("DSA By Made easy",449.00f);
        Bike bike = new Bike("CB shine",65000.00f);
        Student2 s = new Student2("John",new Heart("Pump blood",1.5f),new Brain("co-ordinate",2.5f),"PCE",216);
        s.display();
        s.hasBike(bike);
        s.hasBook(b);
    }
}
