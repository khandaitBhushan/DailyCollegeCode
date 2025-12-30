package ClassAssignments.Assignments_15;

class Trainer{
    void teach(){
        System.out.println("Trainer : teaches");
    }
    // inherited method
    void  work(){
        System.out.println("Trainer work");
    }
}
class JavaTrainer extends Trainer{
    // override method
    void teach(){
        System.out.println("Java Trainer : teaches");
    }
    // specialized method
    void java(){
        System.out.println("Java ");
    }
}
class AptiTrainer extends Trainer{
    void teach(){
        System.out.println("Apti Trainer : teaches");
    }
}
class TestTrainer extends Trainer{
    void teach(){
        System.out.println("Test Trainer : teaches");
    }
}
public class TrainerApp {
    public static void main(String[] args) {
        helper(new JavaTrainer());
        helper(new TestTrainer());
        helper(new AptiTrainer());
        Trainer t = new JavaTrainer();
//       t.java();         // NOT ALLOWED PARENT CANNOT ACCESS CHILD SPECIALIZED METHODS
//        PARENT ONLY  can access override, inherited method with parent referce to child class

        ((JavaTrainer) t).java();
    }
    static void helper(Trainer t){
        t.teach();
    }
}
