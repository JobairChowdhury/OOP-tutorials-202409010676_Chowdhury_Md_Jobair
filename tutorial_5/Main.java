/**
 * Main.java
 * Tutorial 5 (Week 7) - Smart Home Appliance Management System
 * Every object is stored in an Appliance reference, so the same methods
 * can be called on all of them without knowing how each one works inside.
 */
public class Main {

    public static void main(String[] args) {

        Appliance a1 = new WashingMachine("LG");
        Appliance a2 = new Refrigerator("Panasonic");

        a1.displayBrand();
        a1.turnOn();
        a1.operate();
        a1.turnOff();

        System.out.println();

        a2.displayBrand();
        a2.turnOn();
        a2.operate();
        a2.turnOff();

        // the two extra appliances
        Appliance a3 = new AirConditioner("Daikin");
        Appliance a4 = new Television("Samsung");

        System.out.println();

        a3.displayBrand();
        a3.turnOn();
        a3.operate();
        a3.turnOff();

        System.out.println();

        a4.displayBrand();
        a4.turnOn();
        a4.operate();
        a4.turnOff();
    }
}
