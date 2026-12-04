/**
 * Main.java
 * Tutorial 4 (Week 6) - Employee and Lecturer
 * Creates a Lecturer and displays the details it inherits from Employee
 * plus its own subject and department.
 */
public class Main {

    public static void main(String[] args) {

        Lecturer l1 = new Lecturer("L100", "Dr Ahmad", "Java Programming",
                "Faculty of Information Technology");

        l1.displayInfo();        // inherited from Employee
        l1.displaySubject();
        l1.displayDepartment();
    }
}
