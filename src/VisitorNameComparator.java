import java.util.Comparator;

/**
 * Orders visitors by name and then by ticket type.
 * The ticket type decides the order when two visitors have the same name.
 */
public class VisitorNameComparator implements Comparator<Visitor> {

    /**
     * Creates a comparator for ordering visitors by name and ticket type.
     */
    public VisitorNameComparator() {
    }

    /**
     * Compares two visitors by name and ticket type.
     *
     * @param first  the first visitor
     * @param second the second visitor
     * @return a negative value, zero, or a positive value
     */
    @Override
    public int compare(Visitor first, Visitor second) {
        int nameResult = first.getName().compareToIgnoreCase(second.getName());
        if (nameResult != 0) {
            return nameResult;
        }

        int ticketResult = first.getTicketType().compareToIgnoreCase(second.getTicketType());
        if (ticketResult != 0) {
            return ticketResult;
        }

        return first.getId().compareTo(second.getId());
    }
}
