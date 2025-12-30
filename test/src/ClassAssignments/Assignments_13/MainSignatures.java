package ClassAssignments.Assignments_13;
class p{
    int x = 10;
    p(){
        System.out.println("parent");
    }
}
class a extends p{
    int x = 20;
    a(){
        System.out.println("child");
    }
}
public class MainSignatures {
    public static void main(String[] args) {
        System.out.println(args);
        p w = new a();
        System.out.println(w.x);
//        main(10);
    }
//    public static void main(int args) {
//        System.out.println(args);
//    }
//    public static void main(String... args) {
//        System.out.println("hello");
//        main("hello args");
//    }
}
