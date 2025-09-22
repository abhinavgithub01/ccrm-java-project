// FILE: src/edu/ccrm/domain/Person.java
package edu.ccrm.domain;

/**
 * Demonstrates Abstraction.
 * This is the base class for Student and Instructor.
 */
public abstract class Person {
    private final int id;
    private String fullName;
    private String email;

    public Person(int id, String fullName, String email) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
    }

    /**
     * Abstract method that must be implemented by all subclasses.
     * This is a key part of achieving Polymorphism.
     */
    public abstract String getProfileDetails();

    // Standard getters and setters demonstrating Encapsulation
    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
// END OF FILE: src/edu/ccrm/domain/Person.java

