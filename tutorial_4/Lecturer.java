/**
 * Lecturer.java
 * Tutorial 4 (Week 6) - Employee and Lecturer
 * A Lecturer is an Employee who also teaches a subject.
 * "department" is the extra variable added for the activity.
 */
public class Lecturer extends Employee {

    private String subject;
    private String department;

    public Lecturer(String id, String name, String subject, String department) {

        super(id, name);
        this.subject = subject;
        this.department = department;

    }

    public void displaySubject() {

        System.out.println("Subject     : " + subject);

    }

    public void displayDepartment() {

        System.out.println("Department  : " + department);

    }
}
