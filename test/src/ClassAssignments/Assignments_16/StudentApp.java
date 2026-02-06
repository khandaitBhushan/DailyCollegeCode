package ClassAssignments.Assignments_16;
class Book{
    String name;
    float price;

    public Book(String name, float price) {
        this.name = name;
        this.price = price;
    }
}
class Heart{
    String job;
    float weight;

    public Heart(String job, float weight) {
        this.job = job;
        this.weight = weight;
    }
}
class Brain{
    String job;
    float weight;

    public Brain(String job, float weight) {
        this.job = job;
        this.weight = weight;
    }
}
class Bike{
    String name;
    float price;

    public Bike(String name, float price) {
        this.name = name;
        this.price = price;
    }
}
class Student{
    String name;
    Heart heart;
    Brain brain;

    public Student(String name, Heart heart, Brain brain) {
        this.name = name;
        this.heart = heart;
        this.brain = brain;
    }

    void hasBike(Bike b){
        System.out.println("Bike name : "+b.name);
        System.out.println("Bike price : "+b.price);
    }

    void hasBook(Book b){
        System.out.println("Book name : "+b.name);
        System.out.println("book price : "+b.price);
    }
    void display(){
        System.out.println("Student name : "+this.name);
        System.out.println("Brain job : "+this.brain.job);
        System.out.println("Brain weight : "+this.brain.weight);
        System.out.println("Heart job : "+this.heart.job);
        System.out.println("Heart weight : "+this.heart.weight);
    }
}
public class StudentApp {
    public static void main(String[] args) {
        Book b = new Book("DSA By Made easy",449.00f);
        Bike bike = new Bike("CB shine",65000.00f);
        Student s = new Student("John",new Heart("Pump blood",1.5f),new Brain("co-ordinate",2.5f));
        s.display();
        s.hasBike(bike);
        s.hasBook(b);
    }
}
