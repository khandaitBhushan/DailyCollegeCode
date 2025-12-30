package ClassAssignments.Assignments_13;

import java.util.Scanner;

class Triangle{
    static float half = 0.5f;
    float base;
    float height;
    Triangle(float base, float height){
        this.base = base;
        this.height = height;
    }
    void dispArea(){
        System.out.println(this.base*this.height*Triangle.half);
    }
}
public class AreaOfTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Triangle t = new Triangle(sc.nextFloat(),sc.nextFloat());
        t.dispArea();
        sc.close();
    }
}
