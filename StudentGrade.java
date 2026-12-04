import java.util.Scanner;

/**
 * StudentGrade.java
 * Tutorial 1 (Week 1)
 * Asks for a student's name and their mark (0-100), then works out
 * the letter grade and whether they passed.
 */
public class StudentGrade {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("===== STUDENT GRADE CALCULATOR =====");

        System.out.print("Enter student name: ");
        String name = input.nextLine();

        System.out.print("Enter mark (0-100): ");
        double mark = input.nextDouble();

        // make sure the mark actually makes sense before grading it
        if (mark < 0 || mark > 100) {
            System.out.println("Invalid mark! It must be between 0 and 100.");
        } else {
            String grade = getGrade(mark);
            String status = (mark >= 50) ? "PASS" : "FAIL";

            System.out.println("------------------------------------");
            System.out.printf("Name   : %s%n", name);
            System.out.printf("Mark   : %.1f%n", mark);
            System.out.printf("Grade  : %s%n", grade);
            System.out.printf("Status : %s%n", status);
            System.out.println("------------------------------------");
        }

        input.close();
    }

    // turns a mark into a letter grade
    public static String getGrade(double mark) {
        if (mark >= 80) {
            return "A";
        } else if (mark >= 70) {
            return "B";
        } else if (mark >= 60) {
            return "C";
        } else if (mark >= 50) {
            return "D";
        } else {
            return "F";
        }
    }
}
