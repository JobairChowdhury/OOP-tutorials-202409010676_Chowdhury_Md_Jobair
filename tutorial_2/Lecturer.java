/**
 * Lecturer.java
 * Tutorial 2 (Week 3-4)
 * A Lecturer is also a Person, with their own way of introducing themselves.
 */
class Lecturer extends Person {

    public Lecturer(String name, String id) {
        super(name, id);
    }

    @Override
    public void introduce() {
        System.out.println("I am a lecturer.");
    }
}
