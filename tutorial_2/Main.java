/**
 * Main.java
 * Tutorial 2 (Week 3-4)
 * Creates a Person, a Student and a Lecturer and lets each one introduce itself.
 */
public class Main {

    public static void main(String[] args) {

        Person p1 = new Person("Ali", "P001");
        Person p2 = new Student("Jobair", "S001");
        Person p3 = new Lecturer("Dr. Tan", "L001");

        p1.introduce();
        p2.introduce();
        p3.introduce();
    }

}
