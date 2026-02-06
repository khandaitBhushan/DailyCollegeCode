package ClassAssignments.Assignments_17;

public class ErrorTrackDemo {
    public static void main(String[] args) {
        try{
            System.out.println(1/0);
        }catch (NoClassDefFoundError i){
            System.out.println(i);
        }
    }
    static void dis(){
        System.out.println("hello");
        try {
            dis();
        }
        catch (Error e){
            System.out.println("Error handled");
        }
    }
}
