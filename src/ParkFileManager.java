import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Saves a park to a text file and loads it back.
 * The file uses one record per line and a semicolon delimiter.
 */
public class ParkFileManager {

    /**
     * Prevents objects of this utility class from being created.
     */
    private ParkFileManager() {
    }

    /**
     * Saves the attractions, operators, waiting lines and histories of a
     * park to a text file.
     *
     * @param park     the park to save
     * @param fileName the file to write
     */
    public static void savePark(Park park, String fileName) {
        if (park == null) {
            System.out.println("Cannot save a null park.");
            return;
        }
        if (fileName == null || fileName.trim().isEmpty()) {
            System.out.println("Cannot save the park without a file name.");
            return;
        }

        HashMap<String, Staff> staffById = new HashMap<>();
        HashMap<String, Visitor> visitorById = new HashMap<>();
        ArrayList<Attraction> attractions = park.getAllAttractions();

        for (Attraction attraction : attractions) {
            if (attraction.getOperator() != null) {
                Staff operator = attraction.getOperator();
                staffById.put(operator.getId(), operator);
            }
            for (Visitor visitor : attraction.getWaitingVisitors()) {
                visitorById.put(visitor.getId(), visitor);
            }
            for (Visitor visitor : attraction.getHistoryVisitors()) {
                visitorById.put(visitor.getId(), visitor);
            }
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Staff staff : staffById.values()) {
                writer.write("STAFF;" + staff.getId()
                        + ";" + clean(staff.getName())
                        + ";" + staff.getAge()
                        + ";" + clean(staff.getJobRole()));
                writer.newLine();
            }

            for (Visitor visitor : visitorById.values()) {
                writer.write("VISITOR;" + visitor.getId()
                        + ";" + clean(visitor.getName())
                        + ";" + visitor.getAge()
                        + ";" + clean(visitor.getTicketType()));
                writer.newLine();
            }

            for (Attraction attraction : attractions) {
                String operatorId = attraction.getOperator() == null
                        ? "-" : attraction.getOperator().getId();

                if (attraction instanceof Ride) {
                    Ride ride = (Ride) attraction;
                    writer.write("ATTRACTION;RIDE;"
                            + ride.getId() + ";"
                            + clean(ride.getName()) + ";"
                            + ride.getBatchSize() + ";"
                            + ride.getCyclesRun() + ";"
                            + operatorId + ";"
                            + ride.isClosed() + ";"
                            + clean(ride.getInspectionResult()));
                } else if (attraction instanceof Show) {
                    writer.write("ATTRACTION;SHOW;"
                            + attraction.getId() + ";"
                            + clean(attraction.getName()) + ";"
                            + attraction.getBatchSize() + ";"
                            + attraction.getCyclesRun() + ";"
                            + operatorId);
                }
                writer.newLine();
            }

            for (Attraction attraction : attractions) {
                for (Visitor visitor : attraction.getWaitingVisitors()) {
                    writer.write("QUEUE;" + attraction.getId()
                            + ";" + visitor.getId());
                    writer.newLine();
                }
                for (Visitor visitor : attraction.getHistoryVisitors()) {
                    writer.write("HISTORY;" + attraction.getId()
                            + ";" + visitor.getId());
                    writer.newLine();
                }
            }

            System.out.println("Park saved to " + fileName + ".");
            System.out.println("  Staff saved: " + staffById.size());
            System.out.println("  Visitors saved: " + visitorById.size());
            System.out.println("  Attractions saved: " + attractions.size());
        } catch (IOException exception) {
            System.out.println("Could not save the park to " + fileName
                    + ": " + exception.getMessage());
        }
    }

    /**
     * Loads a park from a text file. Bad lines are reported and skipped
     * so that one bad record does not lose the rest of the file.
     *
     * @param fileName the file to read
     * @return the loaded park, or an empty park when the file cannot be read
     */
    public static Park loadPark(String fileName) {
        Park park = new Park("Loaded Park");
        if (fileName == null || fileName.trim().isEmpty()) {
            System.out.println("Cannot load a park without a file name.");
            return park;
        }

        ArrayList<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        } catch (IOException exception) {
            System.out.println("Could not load the park from " + fileName
                    + ": " + exception.getMessage());
            return park;
        }

        HashMap<String, Staff> staffById = new HashMap<>();
        HashMap<String, Visitor> visitorById = new HashMap<>();
        HashMap<String, Attraction> attractionById = new HashMap<>();

        // First pass: read staff and visitors.
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] parts = line.split(";", -1);
            try {
                if (parts[0].equals("STAFF")) {
                    loadStaff(parts, staffById);
                } else if (parts[0].equals("VISITOR")) {
                    loadVisitor(parts, visitorById);
                }
            } catch (RuntimeException exception) {
                reportBadLine(i, line, exception);
            }
        }

        // Second pass: read attractions.
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] parts = line.split(";", -1);
            try {
                if (parts[0].equals("ATTRACTION")) {
                    loadAttraction(parts, park, staffById, attractionById);
                }
            } catch (RuntimeException exception) {
                reportBadLine(i, line, exception);
            }
        }

        // Third pass: read waiting lines and histories.
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] parts = line.split(";", -1);
            try {
                if (parts[0].equals("QUEUE") || parts[0].equals("HISTORY")) {
                    loadQueueOrHistory(parts, attractionById, visitorById);
                }
            } catch (RuntimeException exception) {
                reportBadLine(i, line, exception);
            }
        }

        System.out.println("Park loaded from " + fileName + ".");
        System.out.println("  Staff loaded: " + staffById.size());
        System.out.println("  Visitors loaded: " + visitorById.size());
        System.out.println("  Attractions loaded: " + park.getAttractionCount());
        return park;
    }

    /**
     * Loads one staff record.
     *
     * @param parts     the split record
     * @param staffById the staff map to update
     */
    private static void loadStaff(String[] parts, HashMap<String, Staff> staffById) {
        if (parts.length < 5) {
            throw new IllegalArgumentException("STAFF record needs 5 fields.");
        }
        Staff staff = new Staff(parts[1], parts[2],
                Integer.parseInt(parts[3]), parts[4]);
        staffById.put(staff.getId(), staff);
    }

    /**
     * Loads one visitor record.
     *
     * @param parts       the split record
     * @param visitorById the visitor map to update
     */
    private static void loadVisitor(String[] parts, HashMap<String, Visitor> visitorById) {
        if (parts.length < 5) {
            throw new IllegalArgumentException("VISITOR record needs 5 fields.");
        }
        Visitor visitor = new Visitor(parts[1], parts[2],
                Integer.parseInt(parts[3]), parts[4]);
        visitorById.put(visitor.getId(), visitor);
    }

    /**
     * Loads one attraction record.
     *
     * @param parts          the split record
     * @param park           the park to update
     * @param staffById      the loaded staff
     * @param attractionById the loaded attractions
     */
    private static void loadAttraction(String[] parts, Park park,
            HashMap<String, Staff> staffById,
            HashMap<String, Attraction> attractionById) {
        if (parts.length < 7) {
            throw new IllegalArgumentException("ATTRACTION record needs at least 7 fields.");
        }

        String type = parts[1];
        String id = parts[2];
        String name = parts[3];
        int batchSize = Integer.parseInt(parts[4]);
        int cyclesRun = Integer.parseInt(parts[5]);
        String operatorId = parts[6];

        Staff operator = operatorId.equals("-") ? null : staffById.get(operatorId);
        if (!operatorId.equals("-") && operator == null) {
            System.out.println("Operator ID " + operatorId
                    + " was not found for attraction " + id + ".");
        }

        if (attractionById.containsKey(id)) {
            throw new IllegalArgumentException("Duplicate attraction ID " + id + ".");
        }

        Attraction attraction;
        if (type.equals("RIDE")) {
            if (parts.length < 9) {
                throw new IllegalArgumentException("RIDE record needs 9 fields.");
            }
            Ride ride = new Ride(id, name, batchSize, cyclesRun);
            if (operator != null) {
                ride.assignOperator(operator);
            }
            boolean closed = Boolean.parseBoolean(parts[7]);
            if (closed) {
                ride.startInspection();
                ride.recordInspection(parts[8]);
            }
            attraction = ride;
        } else if (type.equals("SHOW")) {
            Show show = new Show(id, name, batchSize, cyclesRun);
            if (operator != null) {
                show.assignOperator(operator);
            }
            attraction = show;
        } else {
            throw new IllegalArgumentException("Unknown attraction type " + type + ".");
        }

        attractionById.put(id, attraction);
        park.registerAttraction(attraction);
    }

    /**
     * Loads one waiting-line or history record.
     *
     * @param parts          the split record
     * @param attractionById the loaded attractions
     * @param visitorById    the loaded visitors
     */
    private static void loadQueueOrHistory(String[] parts,
            HashMap<String, Attraction> attractionById,
            HashMap<String, Visitor> visitorById) {
        if (parts.length < 3) {
            throw new IllegalArgumentException(parts[0] + " record needs 3 fields.");
        }

        Attraction attraction = attractionById.get(parts[1]);
        Visitor visitor = visitorById.get(parts[2]);

        if (attraction == null) {
            System.out.println("Attraction ID " + parts[1]
                    + " was not found for " + parts[0] + " record.");
            return;
        }
        if (visitor == null) {
            System.out.println("Visitor ID " + parts[2]
                    + " was not found for " + parts[0] + " record.");
            return;
        }

        if (parts[0].equals("QUEUE")) {
            attraction.addVisitor(visitor);
        } else {
            attraction.recordVisitorInHistory(visitor);
        }
    }

    /**
     * Reports a bad line and continues loading.
     *
     * @param index     the zero-based line index
     * @param line      the bad line
     * @param exception the problem that occurred
     */
    private static void reportBadLine(int index, String line, RuntimeException exception) {
        System.out.println("Skipped bad line " + (index + 1) + ": "
                + exception.getMessage());
        System.out.println("  " + line);
    }

    /**
     * Replaces the delimiter so that it cannot break the file format.
     *
     * @param value the value to clean
     * @return a value without semicolons
     */
    private static String clean(String value) {
        if (value == null) {
            return "";
        }
        return value.replace(';', ',');
    }
}
