/**
 * Represents a member of staff who works in the theme park.
 * A staff member can operate an attraction and carry out inspections.
 */
public class Staff extends Person {

    private static final String DEFAULT_JOB_ROLE = "Park Staff";

    private final String jobRole;

    /**
     * Creates a staff member with the default job role.
     *
     * @param id   the numeric identifier of the staff member
     * @param name the full name of the staff member
     * @param age  the age of the staff member in years
     */
    public Staff(String id, String name, int age) {
        this(id, name, age, DEFAULT_JOB_ROLE);
    }

    /**
     * Creates a staff member with the supplied details.
     *
     * @param id      the numeric identifier of the staff member
     * @param name    the full name of the staff member
     * @param age     the age of the staff member in years
     * @param jobRole the job role of the staff member
     * @throws IllegalArgumentException if the job role is invalid
     */
    public Staff(String id, String name, int age, String jobRole) {
        super(id, name, age);

        if (jobRole == null || jobRole.trim().isEmpty()) {
            throw new IllegalArgumentException("Job role cannot be null or empty.");
        }
        this.jobRole = jobRole.trim();
    }

    /**
     * Returns the job role of this staff member.
     *
     * @return the job role
     */
    public String getJobRole() {
        return jobRole;
    }

    /**
     * Carries out an inspection on an inspectable object.
     * The object is closed while the inspection is in progress and
     * reopened when the inspection finishes.
     *
     * @param item   the object to inspect
     * @param result the result of the inspection
     */
    public void performInspection(Inspectable item, String result) {
        if (item == null) {
            System.out.println(getName() + " cannot inspect a null object.");
            return;
        }
        if (item.isClosed()) {
            System.out.println(getName()
                    + " cannot inspect because the object is already closed: "
                    + item.getStatus());
            return;
        }

        String inspectionResult = result;
        if (inspectionResult == null || inspectionResult.trim().isEmpty()) {
            inspectionResult = "No result recorded";
        }

        System.out.println(getName() + " starts an inspection.");
        item.startInspection();
        System.out.println("  Closed during inspection: " + item.isClosed());
        item.recordInspection(inspectionResult);
        item.finishInspection();
        System.out.println(getName() + " finishes the inspection. Current status: "
                + item.getStatus());
    }

    /**
     * Returns a readable description of this staff member.
     *
     * @return the staff member's details
     */
    @Override
    public String toString() {
        return super.toString() + ", Job role: " + jobRole;
    }
}
