package ClassAssignments.Assignments_02;

abstract class Vehicle {
    protected String vehicleCategory;
    protected int vehicleSeaterNum;
    protected double torque;
    protected String numberPlate;

    public Vehicle(String vehicleCategory, int vehicleSeaterNum, double torque, String numberPlate) {
        this.vehicleCategory = vehicleCategory;
        this.vehicleSeaterNum = vehicleSeaterNum;
        this.torque = torque;
        this.numberPlate = numberPlate;
    }

    abstract void start();
}

class Car extends Vehicle {
    private String name;
    private double price;
    private double avg;

    public Car(String vehicleCategory, int vehicleSeaterNum, double torc, String numberPlate, String name, double price, double avg) {
        super(vehicleCategory, vehicleSeaterNum, torc, numberPlate);
        this.name = name;
        this.price = price;
        this.avg = avg;
    }

    @Override
    void start() {
        System.out.println(this.name + " Started !\nLet's check " + this.vehicleCategory);
        System.out.println("Torc : " + this.torque + "\nAvarage : " + this.avg);
    }
}

class Bike extends Vehicle {
    private String name;
    private double price;
    private double avarage;

    public Bike(String vehicleCategory, int vehicleSeaterNum, double torc, String numberPlate, String name, double price, double avarage) {
        super(vehicleCategory, vehicleSeaterNum, torc, numberPlate);
        this.name = name;
        this.price = price;
        this.avarage = avarage;
    }

    @Override
    void start() {
        System.out.println(this.name + " Started !\nLet's check " + this.vehicleCategory);
        System.out.println("Torc : " + this.torque + "\nAvarage : " + this.avarage);
    }
}

public class VehicleDrive {
    public static void main(String[] args) {
        Car car = new Car("SUV", 6, 400, "MH36AB5040", "Mahindra 400", 150000.00, 12.40);
        Bike bike = new Bike("Sport-Bike", 2, 120, "MH36AW3949", "Kawasaki", 250000, 27.00);
        bike.start();
        System.out.println();
        car.start();
    }
}
