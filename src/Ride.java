/**
 * Represents a ride in the theme park.
 * A ride can run only when it has an operator, at least one waiting
 * visitor, and it is not closed for inspection.
 */
public class Ride extends Attraction implements Inspectable {

    private boolean closedForInspection;
    private String inspectionResult;

    /**
     * Creates a ride with no cycles recorded.
     *
     * @param id        the unique identifier of the ride
     * @param name      the name of the ride
     * @param batchSize the maximum number of visitors served per cycle
     */
    public Ride(String id, String name, int batchSize) {
        this(id, name, batchSize, 0);
    }

    /**
     * Creates a ride with the supplied details.
     *
     * @param id        the unique identifier of the ride
     * @param name      the name of the ride
     * @param batchSize the maximum number of visitors served per cycle
     * @param cyclesRun the number of cycles already run
     */
    public Ride(String id, String name, int batchSize, int cyclesRun) {
        super(id, name, batchSize, cyclesRun);
        this.closedForInspection = false;
        this.inspectionResult = "Not inspected";
    }

    /**
     * Returns the type of this attraction.
     *
     * @return the type name
     */
    @Override
    public String getType() {
        return "Ride";
    }

    /**
     * A ride can run when it has an operator, waiting visitors and is
     * not closed for inspection.
     *
     * @return true when the ride can run
     */
    @Override
    protected boolean canRun() {
        return getOperator() != null
                && getWaitingCount() > 0
                && !closedForInspection;
    }

    /**
     * Returns the reason why this ride cannot run.
     *
     * @return a short reason message
     */
    @Override
    protected String getCannotRunReason() {
        if (getOperator() == null) {
            return "no operator is assigned.";
        }
        if (getWaitingCount() == 0) {
            return "no visitors are waiting.";
        }
        if (closedForInspection) {
            return "the ride is closed for inspection.";
        }
        return "the ride is not ready.";
    }

    /**
     * Starts an inspection and closes the ride.
     */
    @Override
    public void startInspection() {
        if (closedForInspection) {
            System.out.println(getName() + " is already closed for inspection.");
            return;
        }
        closedForInspection = true;
        inspectionResult = "Inspection in progress";
        System.out.println(getName() + " is now closed for inspection.");
    }

    /**
     * Records the result of the current inspection.
     *
     * @param result the inspection result
     */
    @Override
    public void recordInspection(String result) {
        if (!closedForInspection) {
            System.out.println(getName() + " is not currently under inspection.");
            return;
        }
        if (result == null || result.trim().isEmpty()) {
            inspectionResult = "No result recorded";
        } else {
            inspectionResult = result.trim();
        }
        System.out.println("Inspection result for " + getName() + ": " + inspectionResult);
    }

    /**
     * Finishes the inspection and reopens the ride.
     */
    @Override
    public void finishInspection() {
        if (!closedForInspection) {
            System.out.println(getName() + " is not currently closed for inspection.");
            return;
        }
        closedForInspection = false;
        System.out.println(getName() + " has been reopened after inspection.");
    }

    /**
     * Checks whether the ride is closed for inspection.
     *
     * @return true when the ride is closed
     */
    @Override
    public boolean isClosed() {
        return closedForInspection;
    }

    /**
     * Returns a short description of the ride's current status.
     *
     * @return the current status
     */
    @Override
    public String getStatus() {
        if (closedForInspection) {
            return "Closed for inspection";
        }
        return "Open";
    }

    /**
     * Returns the result of the most recent inspection.
     *
     * @return the inspection result
     */
    @Override
    public String getInspectionResult() {
        return inspectionResult;
    }

    /**
     * Returns a readable description of this ride.
     *
     * @return the ride's details
     */
    @Override
    public String toString() {
        return super.toString() + " [Inspection: " + getStatus() + "]";
    }
}
