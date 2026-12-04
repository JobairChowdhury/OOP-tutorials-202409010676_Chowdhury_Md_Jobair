/**
 * Employee.java
 * Tutorial 4 (Week 6) - Employee and Lecturer
 * Superclass. Every employee has an ID and a name.
 * The variables are protected so the Lecturer subclass can use them.
 */
public class Employee {

    protected String id;
    protected String name;

    public Employee(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public void displayInfo() {

        System.out.println("Employee ID : " + id);
        System.out.println("Name        : " + name);

    }
}
