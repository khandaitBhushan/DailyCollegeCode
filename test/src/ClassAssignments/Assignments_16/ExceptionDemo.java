package ClassAssignments.Assignments_16;

public class ExceptionDemo {
    public static void main(String[] args) {
        try {
            System.out.println("ans : " + 1 / 0);
        }finally {
            System.out.println("This works");
        }
    }
}
