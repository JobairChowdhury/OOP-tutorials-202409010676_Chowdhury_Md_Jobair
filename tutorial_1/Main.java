/**
 * Main.java
 * Tutorial 1 (Week 2)
 * Creates a Student object and calls its methods.
 */
public class Main {
    public static void main(String[] args) {
        // coding starts here;

        Student s1 = new Student("Jobair", 20, 3.75);

        s1.displayInfo();
        s1.study();
        s1.takeExam();

    }
}
