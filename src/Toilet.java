/**
 * Represents a toilet facility in the theme park.
 * A toilet is not an attraction, but it can be inspected by staff.
 */
public class Toilet implements Inspectable {

    private final String id;
    private final String name;
    private boolean closedForInspection;
    private String inspectionResult;

    /**
     * Creates a toilet with the supplied details.
     *
     * @param id   the unique identifier of the toilet
     * @param name the name or location of the toilet
     * @throws IllegalArgumentException if any supplied value is invalid
     */
    public Toilet(String id, String name) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Toilet ID cannot be null or empty.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Toilet name cannot be null or empty.");
        }
        this.id = id.trim();
        this.name = name.trim();
        this.closedForInspection = false;
        this.inspectionResult = "Not inspected";
    }

    /**
     * Returns the identifier of this toilet.
     *
     * @return the toilet ID
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the name or location of this toilet.
     *
     * @return the toilet name
     */
    public String getName() {
        return name;
    }

    /**
     * Starts an inspection and closes the toilet.
     */
    @Override
    public void startInspection() {
        if (closedForInspection) {
            System.out.println(name + " is already closed for inspection.");
            return;
        }
        closedForInspection = true;
        inspectionResult = "Inspection in progress";
        System.out.println(name + " is now closed for inspection.");
    }

    /**
     * Records the result of the current inspection.
     *
     * @param result the inspection result
     */
    @Override
    public void recordInspection(String result) {
        if (!closedForInspection) {
            System.out.println(name + " is not currently under inspection.");
            return;
        }
        if (result == null || result.trim().isEmpty()) {
            inspectionResult = "No result recorded";
        } else {
            inspectionResult = result.trim();
        }
        System.out.println("Inspection result for " + name + ": " + inspectionResult);
    }

    /**
     * Finishes the inspection and reopens the toilet.
     */
    @Override
    public void finishInspection() {
        if (!closedForInspection) {
            System.out.println(name + " is not currently closed for inspection.");
            return;
        }
        closedForInspection = false;
        System.out.println(name + " has been reopened after inspection.");
    }

    /**
     * Checks whether the toilet is closed for inspection.
     *
     * @return true when the toilet is closed
     */
    @Override
    public boolean isClosed() {
        return closedForInspection;
    }

    /**
     * Returns a short description of the toilet's current status.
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
     * Returns a readable description of this toilet.
     *
     * @return the toilet's details
     */
    @Override
    public String toString() {
        return "Toilet [ID: " + id
                + ", Name: " + name
                + ", Status: " + getStatus()
                + ", Last inspection: " + inspectionResult + "]";
    }
}
