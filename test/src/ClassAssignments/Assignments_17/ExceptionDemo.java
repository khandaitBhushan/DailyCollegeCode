package ClassAssignments.Assignments_17;
class Test1{
  void alph(){
      System.out.println("Connection alpha");
      Test2 t = new Test2();
      t.beta();
      System.out.println("Connection aplpha closed");
  }
}
class Test2{
    void beta(){
        System.out.println("Connection beta");
        Test3 t = new Test3();
        t.gama();
        System.out.println("Connection beta closed");
    }
}class Test3{
    void gama(){
        System.out.println("Connection gama");
        System.out.println(1/0);
        System.out.println("Connection game closed");
    }
}
public class ExceptionDemo {
    public static void main(String[] args) {
        System.out.println("main connection");
        Test1 t = new Test1();
        t.alph();
        System.out.println("main connection closed");
    }
}
