/**
 * Represents a visitor who comes to the theme park.
 * Visitors can be ordered by age and are compared by ID.
 */
public class Visitor extends Person implements Comparable<Visitor> {

    private static final String DEFAULT_TICKET_TYPE = "Standard";

    private final String ticketType;

    /**
     * Creates a visitor with the default ticket type.
     *
     * @param id   the numeric identifier of the visitor
     * @param name the full name of the visitor
     * @param age  the age of the visitor in years
     */
    public Visitor(String id, String name, int age) {
        this(id, name, age, DEFAULT_TICKET_TYPE);
    }

    /**
     * Creates a visitor with the supplied details.
     *
     * @param id         the numeric identifier of the visitor
     * @param name       the full name of the visitor
     * @param age        the age of the visitor in years
     * @param ticketType the type of ticket held by the visitor
     * @throws IllegalArgumentException if the ticket type is invalid
     */
    public Visitor(String id, String name, int age, String ticketType) {
        super(id, name, age);

        if (ticketType == null || ticketType.trim().isEmpty()) {
            throw new IllegalArgumentException("Ticket type cannot be null or empty.");
        }
        this.ticketType = ticketType.trim();
    }

    /**
     * Returns the ticket type of this visitor.
     *
     * @return the ticket type
     */
    public String getTicketType() {
        return ticketType;
    }

    /**
     * Compares visitors by age. The ID is used as a tie-breaker so
     * that the ordering is consistent for visitors of the same age.
     *
     * @param other the visitor to compare with
     * @return a negative value, zero, or a positive value
     */
    @Override
    public int compareTo(Visitor other) {
        if (getAge() < other.getAge()) {
            return -1;
        }
        if (getAge() > other.getAge()) {
            return 1;
        }
        return getId().compareTo(other.getId());
    }

    /**
     * Returns a readable description of this visitor.
     *
     * @return the visitor's details
     */
    @Override
    public String toString() {
        return super.toString() + ", Ticket type: " + ticketType;
    }
}
