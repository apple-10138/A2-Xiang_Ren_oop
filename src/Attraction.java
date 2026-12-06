import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Represents a theme park attraction.
 * Every attraction has a waiting line, a visit history, an operator,
 * a batch size and a record of how many cycles it has run.
 */
public abstract class Attraction {

    private final String id;
    private final String name;
    private final Queue<Visitor> waitingLine;
    private final ArrayList<Visitor> history;
    private final int batchSize;
    private Staff operator;
    private int cyclesRun;

    /**
     * Creates an attraction with no cycles recorded.
     *
     * @param id        the unique identifier of the attraction
     * @param name      the name of the attraction
     * @param batchSize the maximum number of visitors served per cycle
     * @throws IllegalArgumentException if any supplied value is invalid
     */
    public Attraction(String id, String name, int batchSize) {
        this(id, name, batchSize, 0);
    }

    /**
     * Creates an attraction with the supplied details.
     *
     * @param id        the unique identifier of the attraction
     * @param name      the name of the attraction
     * @param batchSize the maximum number of visitors served per cycle
     * @param cyclesRun the number of cycles already run
     * @throws IllegalArgumentException if any supplied value is invalid
     */
    public Attraction(String id, String name, int batchSize, int cyclesRun) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Attraction ID cannot be null or empty.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Attraction name cannot be null or empty.");
        }
        if (batchSize <= 0) {
            throw new IllegalArgumentException("Batch size must be greater than zero.");
        }
        if (cyclesRun < 0) {
            throw new IllegalArgumentException("Cycles run cannot be negative.");
        }

        this.id = id.trim();
        this.name = name.trim();
        this.batchSize = batchSize;
        this.cyclesRun = cyclesRun;
        this.waitingLine = new LinkedList<>();
        this.history = new ArrayList<>();
    }

    /**
     * Returns the unique identifier of this attraction.
     *
     * @return the attraction ID
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the name of this attraction.
     *
     * @return the attraction name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the maximum number of visitors served in one cycle.
     *
     * @return the batch size
     */
    public int getBatchSize() {
        return batchSize;
    }

    /**
     * Returns the number of cycles this attraction has run.
     *
     * @return the cycle count
     */
    public int getCyclesRun() {
        return cyclesRun;
    }

    /**
     * Returns the staff member who is currently operating this attraction.
     *
     * @return the operator, or null when no operator is assigned
     */
    public Staff getOperator() {
        return operator;
    }

    /**
     * Assigns a staff member as the operator of this attraction.
     *
     * @param operator the staff member to assign
     */
    public void assignOperator(Staff operator) {
        if (operator == null) {
            System.out.println(getName() + " cannot assign a null operator.");
            return;
        }
        this.operator = operator;
        System.out.println(operator.getName() + " is now operating " + getName() + ".");
    }

    /**
     * Removes the current operator from this attraction.
     */
    public void removeOperator() {
        if (operator == null) {
            System.out.println(getName() + " has no operator to remove.");
            return;
        }
        String oldOperatorName = operator.getName();
        operator = null;
        System.out.println(oldOperatorName + " is no longer operating " + getName() + ".");
    }

    /**
     * Adds a visitor to the end of the waiting line.
     *
     * @param visitor the visitor to add
     */
    public void addVisitor(Visitor visitor) {
        if (visitor == null) {
            System.out.println(getName() + " cannot add a null visitor.");
            return;
        }
        waitingLine.add(visitor);
        System.out.println(visitor.getName() + " joined the line for " + getName() + ".");
    }

    /**
     * Removes and returns the visitor at the front of the waiting line.
     *
     * @return the next visitor, or null when the line is empty
     */
    public Visitor removeNextVisitor() {
        Visitor nextVisitor = waitingLine.poll();
        if (nextVisitor == null) {
            System.out.println(getName() + " has no visitors waiting.");
            return null;
        }
        System.out.println("Next visitor for " + getName() + ": "
                + nextVisitor.getName() + " (ID " + nextVisitor.getId() + ").");
        return nextVisitor;
    }

    /**
     * Displays every waiting visitor in arrival order.
     */
    public void displayWaitingLine() {
        System.out.println("Waiting line for " + getName() + ":");
        if (waitingLine.isEmpty()) {
            System.out.println("  No visitors waiting.");
            return;
        }
        for (Visitor visitor : waitingLine) {
            System.out.println("  " + visitor);
        }
    }

    /**
     * Records a visitor in the visit history.
     *
     * @param visitor the visitor to record
     */
    public void recordVisitorInHistory(Visitor visitor) {
        if (visitor == null) {
            System.out.println(getName() + " cannot record a null visitor.");
            return;
        }
        history.add(visitor);
        System.out.println(visitor.getName() + " was recorded in the history of "
                + getName() + ".");
    }

    /**
     * Checks whether a visitor appears in the visit history.
     *
     * @param visitor the visitor to search for
     * @return true when the visitor is in the history
     */
    public boolean historyContains(Visitor visitor) {
        boolean found = history.contains(visitor);
        System.out.println("History of " + getName() + " contains "
                + (visitor == null ? "null" : visitor.getName()) + ": " + found);
        return found;
    }

    /**
     * Returns the number of visitors in the visit history.
     * A visitor served more than once is counted more than once.
     *
     * @return the history size
     */
    public int getHistoryCount() {
        return history.size();
    }

    /**
     * Returns the number of visitors currently waiting.
     *
     * @return the waiting line size
     */
    public int getWaitingCount() {
        return waitingLine.size();
    }

    /**
     * Returns the number of seats served by this attraction.
     * This is the same as the history size because repeat visits count.
     *
     * @return the number of seats served
     */
    public int getSeatCount() {
        return history.size();
    }

    /**
     * Displays every visitor in the visit history.
     */
    public void displayHistory() {
        System.out.println("Visit history for " + getName() + ":");
        if (history.isEmpty()) {
            System.out.println("  No visitors in the history.");
            return;
        }
        for (Visitor visitor : history) {
            System.out.println("  " + visitor);
        }
    }

    /**
     * Displays the visit history ordered by visitor age.
     */
    public void displayHistoryByAge() {
        ArrayList<Visitor> copy = getHistoryVisitors();
        Collections.sort(copy);
        printVisitorList(copy, "Visit history for " + getName() + " ordered by age:");
    }

    /**
     * Displays the visit history ordered by visitor name and ticket type.
     */
    public void displayHistoryByName() {
        ArrayList<Visitor> copy = getHistoryVisitors();
        Collections.sort(copy, new VisitorNameComparator());
        printVisitorList(copy,
                "Visit history for " + getName() + " ordered by name and ticket type:");
    }

    /**
     * Returns a copy of the waiting line.
     *
     * @return a list of waiting visitors in arrival order
     */
    public ArrayList<Visitor> getWaitingVisitors() {
        ArrayList<Visitor> copy = new ArrayList<>();
        for (Visitor visitor : waitingLine) {
            copy.add(visitor);
        }
        return copy;
    }

    /**
     * Returns a copy of the visit history.
     *
     * @return a list of visitors in the order they were recorded
     */
    public ArrayList<Visitor> getHistoryVisitors() {
        ArrayList<Visitor> copy = new ArrayList<>();
        for (Visitor visitor : history) {
            copy.add(visitor);
        }
        return copy;
    }

    /**
     * Runs one cycle of this attraction.
     * The shared logic is kept here and the subclasses decide whether
     * the attraction is allowed to run.
     *
     * @return the number of visitors served in this cycle
     */
    public final int runCycle() {
        if (!canRun()) {
            System.out.println(getName() + " cannot run: " + getCannotRunReason());
            return 0;
        }

        int served = serveVisitors();
        cyclesRun++;
        System.out.println(getName() + " completed a cycle. Visitors served: "
                + served + ". Total cycles: " + cyclesRun);
        return served;
    }

    /**
     * Checks whether this attraction is allowed to run a cycle.
     *
     * @return true when a cycle can run
     */
    protected abstract boolean canRun();

    /**
     * Returns the reason why this attraction cannot run.
     *
     * @return a short reason message
     */
    protected abstract String getCannotRunReason();

    /**
     * Returns the type name of this attraction.
     *
     * @return the attraction type, for example "Ride"
     */
    public abstract String getType();

    /**
     * Serves up to the batch size from the front of the waiting line
     * and records each served visitor in the history.
     *
     * @return the number of visitors served
     */
    protected int serveVisitors() {
        int served = 0;
        while (served < batchSize && !waitingLine.isEmpty()) {
            Visitor visitor = waitingLine.poll();
            history.add(visitor);
            served++;
            System.out.println("  Served visitor: " + visitor.getName()
                    + " (ID " + visitor.getId() + ")");
        }
        return served;
    }

    /**
     * Prints a list of visitors with a heading.
     *
     * @param visitors the visitors to print
     * @param heading  the heading to print first
     */
    protected void printVisitorList(ArrayList<Visitor> visitors, String heading) {
        System.out.println(heading);
        if (visitors.isEmpty()) {
            System.out.println("  No visitors to display.");
            return;
        }
        for (Visitor visitor : visitors) {
            System.out.println("  " + visitor);
        }
    }

    /**
     * Returns a readable description of this attraction.
     *
     * @return the attraction's details
     */
    @Override
    public String toString() {
        String operatorName = operator == null ? "None" : operator.getName();
        return "Attraction [ID: " + id
                + ", Name: " + name
                + ", Type: " + getType()
                + ", Operator: " + operatorName
                + ", Batch size: " + batchSize
                + ", Cycles run: " + cyclesRun
                + ", Waiting: " + waitingLine.size()
                + ", History: " + history.size() + "]";
    }
}
