/**
 * Represents a person in the theme park.
 * This class stores the details shared by staff members and visitors.
 */
public abstract class Person {

    private final String id;
    private final String name;
    private final int age;

    /**
     * Creates a person with the supplied details.
     *
     * @param id   the numeric identifier of the person
     * @param name the full name of the person
     * @param age  the age of the person in years
     * @throws IllegalArgumentException if any supplied value is invalid
     */
    public Person(String id, String name, int age) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID cannot be null or empty.");
        }
        if (!isDigitsOnly(id)) {
            throw new IllegalArgumentException("ID must contain digits only.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty.");
        }
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be greater than zero.");
        }

        this.id = id;
        this.name = name.trim();
        this.age = age;
    }

    /**
     * Returns the identifier of this person.
     *
     * @return the numeric identifier
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the name of this person.
     *
     * @return the full name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the age of this person.
     *
     * @return the age in years
     */
    public int getAge() {
        return age;
    }

    /**
     * Checks whether a piece of text contains digits only.
     *
     * @param text the text to check
     * @return true when the text contains only digits
     */
    protected static boolean isDigitsOnly(String text) {
        if (text == null || text.isEmpty()) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);
            if (character < '0' || character > '9') {
                return false;
            }
        }
        return true;
    }

    /**
     * Returns a readable description of this person.
     *
     * @return the person's details
     */
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age;
    }

    /**
     * Compares this person with another object.
     * Two people are equal when they have the same ID.
     *
     * @param other the object to compare with
     * @return true when both objects represent the same person
     */
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Person)) {
            return false;
        }
        Person otherPerson = (Person) other;
        return id.equals(otherPerson.id);
    }

    /**
     * Returns a hash code that is consistent with equals().
     *
     * @return the hash code of the person's ID
     */
    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
