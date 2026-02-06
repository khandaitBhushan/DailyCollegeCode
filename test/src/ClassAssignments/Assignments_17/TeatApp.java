package ClassAssignments.Assignments_17;

public class TeatApp {
    public static void main(String[] args) {
        System.out.println("Main connection established");
        Test4 t4=new Test4();
           try{
               t4.gamma();
           } catch (Exception e) {
               System.out.println("exception handled by main");;
           }
    }
}
class Test6{
    void alph(){
        System.out.println("Connection alpha");
        Test5 t = new Test5();
        t.beta();
        System.out.println("Connection aplpha closed");
    }
}
class Test5{
    void beta(){
        System.out.println("Connection beta");
        Test4 t = new Test4();
        t.gamma();
        System.out.println("Connection beta closed");
    }
}class Test4{
    void gamma(){
        System.out.println("Connection gama");
        System.out.println(1/0);
        System.out.println("Connection game closed");
    }
}