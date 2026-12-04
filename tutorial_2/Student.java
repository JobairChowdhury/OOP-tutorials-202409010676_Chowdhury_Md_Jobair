/**
 * Student.java
 * Tutorial 2 (Week 3-4)
 * A Student is a Person, but introduces themselves differently.
 */
class Student extends Person {

    public Student(String name, String id) {
        super(name, id);
    }

    @Override
    public void introduce() {
        System.out.println("I am a student.");
    }
}
