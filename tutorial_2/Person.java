/**
 * Person.java
 * Tutorial 2 (Week 3-4)
 * Superclass for everyone in the university. Every person has a name and an ID.
 */
class Person {

    private String name;
    private String id;

    public Person(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public void introduce() {
        System.out.println("I am a person.");
    }

}
