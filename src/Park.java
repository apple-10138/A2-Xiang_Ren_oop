import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Manages the whole theme park.
 * Attractions are stored by ID for fast lookup, and the park keeps a
 * park-wide total of visitors served.
 */
public class Park {

    private final String name;
    private final HashMap<String, Attraction> attractions;
    private final AtomicInteger totalVisitorsServed;

    /**
     * Creates an empty park with the supplied name.
     *
     * @param name the name of the park
     * @throws IllegalArgumentException if the name is invalid
     */
    public Park(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Park name cannot be null or empty.");
        }
        this.name = name.trim();
        this.attractions = new HashMap<>();
        this.totalVisitorsServed = new AtomicInteger(0);
    }

    /**
     * Returns the name of the park.
     *
     * @return the park name
     */
    public String getName() {
        return name;
    }

    /**
     * Registers an attraction in the park.
     *
     * @param attraction the attraction to register
     */
    public void registerAttraction(Attraction attraction) {
        if (attraction == null) {
            System.out.println("Cannot register a null attraction.");
            return;
        }
        if (attractions.containsKey(attraction.getId())) {
            System.out.println("Attraction ID " + attraction.getId()
                    + " is already registered.");
            return;
        }
        attractions.put(attraction.getId(), attraction);
        System.out.println("Registered attraction: " + attraction.getName()
                + " (ID " + attraction.getId() + ").");
    }

    /**
     * Finds an attraction by its ID.
     *
     * @param id the attraction ID
     * @return the matching attraction, or null when it is not registered
     */
    public Attraction findAttraction(String id) {
        if (id == null) {
            System.out.println("Cannot find an attraction with a null ID.");
            return null;
        }
        Attraction attraction = attractions.get(id.trim());
        if (attraction == null) {
            System.out.println("No attraction found with ID " + id + ".");
        } else {
            System.out.println("Found attraction: " + attraction.getName()
                    + " (ID " + attraction.getId() + ").");
        }
        return attraction;
    }

    /**
     * Returns the number of registered attractions.
     *
     * @return the attraction count
     */
    public int getAttractionCount() {
        return attractions.size();
    }

    /**
     * Returns a copy of all registered attractions.
     *
     * @return a list of attractions
     */
    public ArrayList<Attraction> getAllAttractions() {
        ArrayList<Attraction> copy = new ArrayList<>();
        for (Attraction attraction : attractions.values()) {
            copy.add(attraction);
        }
        return copy;
    }

    /**
     * Displays every registered attraction.
     */
    public void displayAllAttractions() {
        System.out.println("Attractions in " + name + ":");
        if (attractions.isEmpty()) {
            System.out.println("  No attractions registered.");
            return;
        }
        for (Attraction attraction : attractions.values()) {
            System.out.println("  " + attraction);
        }
    }

    /**
     * Returns the number of seats served by one attraction.
     *
     * @param id the attraction ID
     * @return the seat count, or 0 when the attraction is not registered
     */
    public int getSeatCount(String id) {
        Attraction attraction = findAttraction(id);
        if (attraction == null) {
            return 0;
        }
        return attraction.getSeatCount();
    }

    /**
     * Reports the number of seats served by every attraction.
     */
    public void reportSeatCounts() {
        System.out.println("Seat counts for " + name + ":");
        if (attractions.isEmpty()) {
            System.out.println("  No attractions registered.");
            return;
        }
        for (Attraction attraction : attractions.values()) {
            System.out.println("  " + attraction.getName()
                    + " (ID " + attraction.getId() + "): "
                    + attraction.getSeatCount() + " seats served.");
        }
    }

    /**
     * Returns the number of distinct visitors who have been served
     * anywhere in the park. A visitor served more than once is counted once.
     *
     * @return the number of distinct visitors
     */
    public int getDistinctVisitorCount() {
        HashSet<Visitor> distinctVisitors = new HashSet<>();
        for (Attraction attraction : attractions.values()) {
            for (Visitor visitor : attraction.getHistoryVisitors()) {
                distinctVisitors.add(visitor);
            }
        }
        System.out.println("Distinct visitors served in " + name + ": "
                + distinctVisitors.size());
        return distinctVisitors.size();
    }

    /**
     * Runs one cycle for an attraction and updates the park-wide total.
     *
     * @param attraction the attraction to run
     * @return the number of visitors served in this cycle
     */
    public int runCycleForAttraction(Attraction attraction) {
        if (attraction == null) {
            System.out.println("Cannot run a cycle for a null attraction.");
            return 0;
        }
        int served = attraction.runCycle();
        totalVisitorsServed.addAndGet(served);
        System.out.println("Park-wide served total: " + totalVisitorsServed.get());
        return served;
    }

    /**
     * Finds an attraction by ID and runs one cycle for it.
     *
     * @param id the attraction ID
     * @return the number of visitors served in this cycle
     */
    public int runCycleForAttraction(String id) {
        Attraction attraction = findAttraction(id);
        if (attraction == null) {
            return 0;
        }
        return runCycleForAttraction(attraction);
    }

    /**
     * Returns the park-wide total of visitors served.
     *
     * @return the total number of visitors served
     */
    public int getTotalVisitorsServed() {
        return totalVisitorsServed.get();
    }

    /**
     * Returns a readable description of this park.
     *
     * @return the park's details
     */
    @Override
    public String toString() {
        return "Park [Name: " + name
                + ", Attractions: " + attractions.size()
                + ", Total served: " + totalVisitorsServed.get() + "]";
    }
}
