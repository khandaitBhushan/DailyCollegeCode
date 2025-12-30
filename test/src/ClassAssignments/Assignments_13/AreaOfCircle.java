package ClassAssignments.Assignments_13;
/*
    such variable which going to stay same regardless of the object should be declared
    as static
    such variable whose value can be different for different object can be created as instance

*/
public class AreaOfCircle {
    float radius;
    float pi ;
    static float area=3.14f;
    AreaOfCircle(float radius){
        this.radius =radius;
    }

    float calculateArea(){
        return AreaOfCircle.area = this.pi*this.radius*this.radius;
    }
    void disp(){
        System.out.println("Area of circle with radius "+radius+ " is : "+this.calculateArea());
    }

    public static void main(String[] args) {
        AreaOfCircle c1 = new AreaOfCircle(5);
        c1.disp();
    }
}
