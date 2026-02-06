package ClassAssignments.Assignments_15;

class Charger{
   String name;
   double price;
   Charger(String name,double price){
       this.name = name;
       this.price = price;
   }
}
class OperatingSystem{
    String name;
    String version;

    public OperatingSystem(String name, String version) {
        this.name = name;
        this.version = version;
    }
}
class Laptop{
    String name;
    double price;
    OperatingSystem os;
    Charger charger;

    public Laptop(String name, double price, OperatingSystem os, Charger charger) {
        this.name = name;
        this.price = price;
        this.os = os;
        this.charger = charger;
    }
    void display(){
        System.out.println("Name : "+this.name);
        System.out.println("Price : "+this.price);
        System.out.println("Operating System : "+os.name);
        System.out.println("Os version : "+os.version);
        System.out.println("Charger name : "+charger.name);
        System.out.println("Charger price : "+charger.price+"\n");
    }
}
public class HasARelationshipExample {
    public static void main(String[] args) {
        Charger hpSupport = new Charger("HP support",4500.00);
        OperatingSystem windows = new OperatingSystem("Windows","24Hp.00.21");
        Laptop hp = new Laptop("Hp-15 series",65000.00,windows,hpSupport);
        hp.display();
    }
}
