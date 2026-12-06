/**
 * Represents something in the park that can be inspected by staff.
 * A ride and a toilet can be inspected, but a show cannot.
 */
public interface Inspectable {

    /**
     * Starts an inspection and closes the object.
     */
    void startInspection();

    /**
     * Records the result of the current inspection.
     *
     * @param result the inspection result
     */
    void recordInspection(String result);

    /**
     * Finishes the inspection and reopens the object.
     */
    void finishInspection();

    /**
     * Checks whether the object is currently closed for inspection.
     *
     * @return true when the object is closed
     */
    boolean isClosed();

    /**
     * Returns a short description of the current status.
     *
     * @return the current status
     */
    String getStatus();

    /**
     * Returns the result of the most recent inspection.
     *
     * @return the inspection result
     */
    String getInspectionResult();
}
