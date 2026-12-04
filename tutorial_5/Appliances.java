/**
 * Appliances.java
 * Tutorial 5 (Week 7) - Smart Home Appliance Management System
 *
 * Appliance is an abstract class: it gives every appliance the same common
 * interface (displayBrand, turnOn, turnOff, operate) but hides HOW each one
 * actually works. Each subclass fills in operate() in its own way.
 *
 * Note: the classes here are not public because Java only allows one public
 * class per file, and it has to match the file name.
 */
abstract class Appliance {

    protected String brand;

    public Appliance(String brand) {
        this.brand = brand;
    }

    public void displayBrand() {
        System.out.println("Brand : " + brand);
    }

    public void turnOn() {
        System.out.println("Power ON");
    }

    public void turnOff() {
        System.out.println("Power OFF");
    }

    // every appliance works differently, so the subclass decides
    public abstract void operate();
}

// ---------- appliances from the expected output ----------

class WashingMachine extends Appliance {

    public WashingMachine(String brand) {
        super(brand);
    }

    @Override
    public void operate() {
        System.out.println("Washing clothes...");
    }
}

class Refrigerator extends Appliance {

    public Refrigerator(String brand) {
        super(brand);
    }

    @Override
    public void operate() {
        System.out.println("Store food & beverages...");
    }
}

// ---------- TWO more appliances added for the activity ----------

class AirConditioner extends Appliance {

    public AirConditioner(String brand) {
        super(brand);
    }

    @Override
    public void operate() {
        System.out.println("Cooling the room...");
    }
}

class Television extends Appliance {

    public Television(String brand) {
        super(brand);
    }

    @Override
    public void operate() {
        System.out.println("Showing TV channels...");
    }
}
