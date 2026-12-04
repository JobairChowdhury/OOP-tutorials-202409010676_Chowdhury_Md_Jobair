/**
 * Student.java
 * Tutorial 3 (Week 5) - Student Information System
 * All the variables are private, so the only way to read or change them
 * is through the getters and setters below (encapsulation).
 */
public class Student {

    private String studentID;
    private String name;
    private double cgpa;
    private String programme;   // the extra variable added for the activity

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCGPA(double cgpa) {
        this.cgpa = cgpa;
    }

    public void setProgramme(String programme) {
        this.programme = programme;
    }

    public String getStudentID() {
        return studentID;
    }

    public String getName() {
        return name;
    }

    public double getCGPA() {
        return cgpa;
    }

    public String getProgramme() {
        return programme;
    }
}
