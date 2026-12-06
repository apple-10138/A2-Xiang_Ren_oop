/**
 * Represents a show in the theme park.
 * A show runs whenever it has an operator, even when nobody is waiting.
 */
public class Show extends Attraction {

    /**
     * Creates a show with no cycles recorded.
     *
     * @param id        the unique identifier of the show
     * @param name      the name of the show
     * @param batchSize the maximum number of visitors admitted per cycle
     */
    public Show(String id, String name, int batchSize) {
        this(id, name, batchSize, 0);
    }

    /**
     * Creates a show with the supplied details.
     *
     * @param id        the unique identifier of the show
     * @param name      the name of the show
     * @param batchSize the maximum number of visitors admitted per cycle
     * @param cyclesRun the number of cycles already run
     */
    public Show(String id, String name, int batchSize, int cyclesRun) {
        super(id, name, batchSize, cyclesRun);
    }

    /**
     * Returns the type of this attraction.
     *
     * @return the type name
     */
    @Override
    public String getType() {
        return "Show";
    }

    /**
     * A show can run whenever it has an operator, even with an empty line.
     *
     * @return true when the show can run
     */
    @Override
    protected boolean canRun() {
        return getOperator() != null;
    }

    /**
     * Returns the reason why this show cannot run.
     *
     * @return a short reason message
     */
    @Override
    protected String getCannotRunReason() {
        if (getOperator() == null) {
            return "no operator is assigned.";
        }
        return "the show is not ready.";
    }
}
