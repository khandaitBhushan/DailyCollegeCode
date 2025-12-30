package ClassAssignments.Assignments_15;

class SecurityForce{
    public void job(){
        System.out.println("Security Force : Protect Nation");
    }
    public void protect(){
        System.out.println("Security Force : Provide protection to country");
    }
}
class Army extends SecurityForce{
    @Override
    public void protect(){
        System.out.println("Army : Protect country border and land");
    }
}
class Navy extends SecurityForce{
    @Override
    public void protect(){
        System.out.println("Navy : Protect country Oceans");
    }
}
class AirForce extends SecurityForce{
    @Override
    public void protect(){
        System.out.println("AirForce : Protect countries air bases");
    }
}
public class NationSecurityApp {
    public static void main(String[] args) {

        SecurityForce army = new Army();
        SecurityForce navy = new Navy();
        SecurityForce airForce = new AirForce();

        army.job();
        navy.job();
        airForce.job();

        System.out.println();

        army.protect();
        navy.protect();
        airForce.protect();
    }
}
