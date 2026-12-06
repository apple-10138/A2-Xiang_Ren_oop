import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/**
 * Demonstrates the theme park system for Assessment 2.
 * The main method is divided into eight logical parts using comments.
 */
public class AssignmentTwo {

    /**
     * Prevents objects of this demonstration class from being created.
     */
    private AssignmentTwo() {
    }

    /**
     * Starts the demonstration.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println(" PROG2004 Assessment 2 - Theme Park System");
        System.out.println("=================================================");

        // Part 1: model the park's people.
        demoPart1();

        // Part 2: model attractions and inspectable objects.
        demoPart2();

        // Part 3: manage a waiting line.
        demoPart3();

        // Part 4: build and order a visit history.
        demoPart4();

        // Part 5: operate a single attraction.
        demoPart5();

        // Part 6: manage the whole park.
        demoPart6();

        // Part 7: back up and restore the park.
        demoPart7();

        // Part 8: run attractions concurrently.
        demoPart8();

        System.out.println("\nAll Assessment 2 demonstrations completed.");
    }

    /**
     * Demonstrates Part 1: staff, visitors and age ordering.
     */
    private static void demoPart1() {
        System.out.println("\n===== PART 1: MODELLING THE PARK'S PEOPLE =====");

        Staff staffOne = new Staff("9001", "Alex Green", 30, "Ride Operator");
        Staff staffTwo = new Staff("9002", "Dana White", 28);

        Visitor visitorOne = new Visitor("7001", "Sam Lee", 30, "Adult");
        Visitor visitorTwo = new Visitor("7002", "Mia Chen", 12, "Child");
        Visitor visitorThree = new Visitor("7003", "Noah Kim", 45, "Adult");
        Visitor visitorFour = new Visitor("7004", "Sam Lee", 25, "Senior");
        Visitor visitorFive = new Visitor("7005", "Ella Park", 20);

        System.out.println("Staff members:");
        System.out.println("  " + staffOne);
        System.out.println("  " + staffTwo);

        System.out.println("Visitors:");
        System.out.println("  " + visitorOne);
        System.out.println("  " + visitorTwo);
        System.out.println("  " + visitorThree);
        System.out.println("  " + visitorFour);
        System.out.println("  " + visitorFive);

        ArrayList<Visitor> visitors = new ArrayList<>();
        visitors.add(visitorOne);
        visitors.add(visitorTwo);
        visitors.add(visitorThree);
        visitors.add(visitorFour);
        visitors.add(visitorFive);

        Collections.sort(visitors);
        System.out.println("Visitors ordered by age:");
        for (Visitor visitor : visitors) {
            System.out.println("  " + visitor);
        }
    }

    /**
     * Demonstrates Part 2: attractions, operators and inspections.
     */
    private static void demoPart2() {
        System.out.println("\n===== PART 2: MODELLING ATTRACTIONS AND CAPABILITIES =====");

        Ride ride = new Ride("R101", "Thunder Coaster", 2);
        Show show = new Show("S201", "Magic Show", 5);
        Toilet toilet = new Toilet("T301", "Main Toilet");

        Staff operator = new Staff("9001", "Alex Green", 30, "Ride Operator");

        System.out.println("Assign and remove an operator:");
        ride.assignOperator(operator);
        ride.removeOperator();
        ride.assignOperator(operator);
        show.assignOperator(operator);

        System.out.println("Inspect a ride:");
        operator.performInspection(ride, "Safety check passed");

        System.out.println("Inspect a toilet:");
        operator.performInspection(toilet, "Cleaning check passed");

        System.out.println("Ride closed after inspection: " + ride.isClosed());
        System.out.println("Toilet closed after inspection: " + toilet.isClosed());
        System.out.println("Show object: " + show);
        System.out.println("Toilet object: " + toilet);
    }

    /**
     * Demonstrates Part 3: adding, displaying and removing waiting visitors.
     */
    private static void demoPart3() {
        System.out.println("\n===== PART 3: THE WAITING LINE =====");

        Ride ride = new Ride("R101", "Thunder Coaster", 2);
        Visitor visitorOne = new Visitor("7001", "Sam Lee", 30, "Adult");
        Visitor visitorTwo = new Visitor("7002", "Mia Chen", 12, "Child");
        Visitor visitorThree = new Visitor("7003", "Noah Kim", 45, "Adult");
        Visitor visitorFour = new Visitor("7004", "Ella Park", 20, "Adult");

        ride.addVisitor(visitorOne);
        ride.addVisitor(visitorTwo);
        ride.addVisitor(visitorThree);
        ride.addVisitor(visitorFour);

        ride.displayWaitingLine();

        Visitor nextVisitor = ride.removeNextVisitor();
        System.out.println("Removed from the front: "
                + (nextVisitor == null ? "None" : nextVisitor.getName()));

        ride.displayWaitingLine();
    }

    /**
     * Demonstrates Part 4: history, duplicate visits and two orderings.
     */
    private static void demoPart4() {
        System.out.println("\n===== PART 4: THE VISIT HISTORY =====");

        Show show = new Show("S201", "Magic Show", 4);
        Visitor visitorOne = new Visitor("7001", "Sam Lee", 30, "Adult");
        Visitor visitorTwo = new Visitor("7002", "Sam Lee", 25, "Senior");
        Visitor visitorThree = new Visitor("7003", "Mia Chen", 12, "Child");

        show.recordVisitorInHistory(visitorOne);
        show.recordVisitorInHistory(visitorTwo);
        show.recordVisitorInHistory(visitorOne);
        show.recordVisitorInHistory(visitorThree);

        show.historyContains(visitorOne);
        System.out.println("History count: " + show.getHistoryCount());

        show.displayHistoryByAge();
        show.displayHistoryByName();
    }

    /**
     * Demonstrates Part 5: running cycles and refusing to run.
     */
    private static void demoPart5() {
        System.out.println("\n===== PART 5: OPERATING AN ATTRACTION =====");

        Ride ride = new Ride("R101", "Thunder Coaster", 2);
        Show show = new Show("S201", "Magic Show", 5);
        Staff operator = new Staff("9001", "Alex Green", 30, "Ride Operator");

        Ride unassignedRide = new Ride("R103", "Test Ride", 2);
        Visitor testVisitor = new Visitor("7201", "Test Visitor", 25, "Adult");
        unassignedRide.addVisitor(testVisitor);
        System.out.println("Ride with no operator:");
        unassignedRide.runCycle();

        Show unassignedShow = new Show("S202", "Test Show", 2);
        System.out.println("Show with no operator:");
        unassignedShow.runCycle();

        ride.assignOperator(operator);
        show.assignOperator(operator);

        Visitor rideVisitorOne = new Visitor("7001", "Sam Lee", 30, "Adult");
        Visitor rideVisitorTwo = new Visitor("7002", "Mia Chen", 12, "Child");
        Visitor rideVisitorThree = new Visitor("7003", "Noah Kim", 45, "Adult");
        Visitor rideVisitorFour = new Visitor("7004", "Ella Park", 20, "Adult");
        Visitor rideVisitorFive = new Visitor("7005", "Chris Park", 22, "Adult");

        ride.addVisitor(rideVisitorOne);
        ride.addVisitor(rideVisitorTwo);
        ride.addVisitor(rideVisitorThree);
        ride.addVisitor(rideVisitorFour);
        ride.addVisitor(rideVisitorFive);

        System.out.println("Ride before cycles:");
        ride.displayWaitingLine();
        ride.displayHistory();
        System.out.println("Ride cycles before: " + ride.getCyclesRun());

        ride.runCycle();
        ride.runCycle();
        ride.runCycle();

        System.out.println("Ride after cycles:");
        ride.displayWaitingLine();
        ride.displayHistory();
        System.out.println("Ride cycles after: " + ride.getCyclesRun());

        System.out.println("Ride with an empty line:");
        ride.runCycle();

        Visitor rideVisitorSix = new Visitor("7006", "Jordan Lee", 26, "Adult");
        ride.addVisitor(rideVisitorSix);
        ride.startInspection();
        System.out.println("Ride closed during inspection: " + ride.isClosed());
        ride.runCycle();
        ride.recordInspection("Maintenance check passed");
        ride.finishInspection();

        System.out.println("Show with an empty house:");
        show.runCycle();
        System.out.println("Show cycles after empty performance: " + show.getCyclesRun());

        Visitor showVisitorOne = new Visitor("7101", "Taylor Kim", 35, "Adult");
        Visitor showVisitorTwo = new Visitor("7102", "Jamie Park", 18, "Adult");
        Visitor showVisitorThree = new Visitor("7103", "Robin Lee", 9, "Child");
        show.addVisitor(showVisitorOne);
        show.addVisitor(showVisitorTwo);
        show.addVisitor(showVisitorThree);
        show.runCycle();

        System.out.println("Show after a normal performance:");
        show.displayWaitingLine();
        show.displayHistory();
        System.out.println("Show cycles: " + show.getCyclesRun());
    }

    /**
     * Demonstrates Part 6: managing several attractions in one park.
     */
    private static void demoPart6() {
        System.out.println("\n===== PART 6: MANAGING THE PARK =====");

        Park park = new Park("Sunshine Park");
        Ride rideOne = new Ride("R101", "Thunder Coaster", 2);
        Ride rideTwo = new Ride("R102", "Ferris Wheel", 3);
        Show show = new Show("S201", "Magic Show", 5);

        Staff operatorOne = new Staff("9001", "Alex Green", 30, "Ride Operator");
        Staff operatorTwo = new Staff("9002", "Dana White", 28, "Ride Operator");
        Staff operatorThree = new Staff("9003", "Casey Brown", 32, "Show Operator");

        rideOne.assignOperator(operatorOne);
        rideTwo.assignOperator(operatorTwo);
        show.assignOperator(operatorThree);

        park.registerAttraction(rideOne);
        park.registerAttraction(rideTwo);
        park.registerAttraction(show);

        Visitor visitorOne = new Visitor("7001", "Sam Lee", 30, "Adult");
        Visitor visitorTwo = new Visitor("7002", "Mia Chen", 12, "Child");
        Visitor visitorThree = new Visitor("7003", "Noah Kim", 45, "Adult");
        Visitor visitorFour = new Visitor("7004", "Ella Park", 20, "Adult");

        rideOne.addVisitor(visitorOne);
        rideOne.addVisitor(visitorTwo);
        rideOne.addVisitor(visitorThree);
        rideTwo.addVisitor(visitorThree);
        rideTwo.addVisitor(visitorFour);
        show.addVisitor(visitorOne);
        show.addVisitor(visitorTwo);

        rideOne.runCycle();
        rideOne.runCycle();
        rideTwo.runCycle();
        show.runCycle();

        park.findAttraction("R101");
        park.displayAllAttractions();
        park.reportSeatCounts();
        park.getDistinctVisitorCount();
    }

    /**
     * Demonstrates Part 7: saving, loading, missing files and bad lines.
     */
    private static void demoPart7() {
        System.out.println("\n===== PART 7: BACKING UP AND RESTORING THE PARK =====");

        Park original = new Park("Backup Park");
        Ride ride = new Ride("R101", "Thunder Coaster", 2);
        Show show = new Show("S201", "Magic Show", 3);
        Staff operator = new Staff("9001", "Alex Green", 30, "Ride Operator");

        ride.assignOperator(operator);
        show.assignOperator(operator);
        original.registerAttraction(ride);
        original.registerAttraction(show);

        Visitor visitorOne = new Visitor("7001", "Sam Lee", 30, "Adult");
        Visitor visitorTwo = new Visitor("7002", "Mia Chen", 12, "Child");
        Visitor visitorThree = new Visitor("7003", "Noah Kim", 45, "Adult");
        Visitor visitorFour = new Visitor("7004", "Ella Park", 20, "Adult");
        Visitor visitorFive = new Visitor("7005", "Chris Park", 22, "Adult");
        Visitor visitorSix = new Visitor("7006", "Jordan Lee", 26, "Adult");

        ride.addVisitor(visitorOne);
        ride.addVisitor(visitorTwo);
        ride.addVisitor(visitorThree);
        ride.runCycle();
        ride.addVisitor(visitorSix);

        show.addVisitor(visitorFour);
        show.addVisitor(visitorFive);
        show.runCycle();

        String backupFileName = "park_backup.txt";
        ParkFileManager.savePark(original, backupFileName);
        Park loaded = ParkFileManager.loadPark(backupFileName);

        System.out.println("Original attractions: " + original.getAttractionCount());
        System.out.println("Loaded attractions: " + loaded.getAttractionCount());
        printAttractionComparison(loaded, ride);
        printAttractionComparison(loaded, show);
        System.out.println("Original park distinct visitor count:");
        original.getDistinctVisitorCount();
        System.out.println("Loaded park distinct visitor count:");
        loaded.getDistinctVisitorCount();

        System.out.println("Loading a missing file:");
        Park missing = ParkFileManager.loadPark("missing_park_file.txt");
        System.out.println("Missing file loaded attractions: "
                + missing.getAttractionCount());

        System.out.println("Loading a corrupt file:");
        createCorruptFile("corrupt_park.txt");
        Park corrupt = ParkFileManager.loadPark("corrupt_park.txt");
        System.out.println("Corrupt file loaded attractions: "
                + corrupt.getAttractionCount());
    }

    /**
     * Demonstrates Part 8: running two attractions concurrently.
     */
    private static void demoPart8() {
        System.out.println("\n===== PART 8: RUNNING THE PARK CONCURRENTLY =====");

        Park park = new Park("Concurrent Park");
        Ride ride = new Ride("R101", "Thunder Coaster", 2);
        Show show = new Show("S201", "Magic Show", 2);
        Staff rideOperator = new Staff("9001", "Alex Green", 30, "Ride Operator");
        Staff showOperator = new Staff("9002", "Dana White", 28, "Show Operator");

        ride.assignOperator(rideOperator);
        show.assignOperator(showOperator);
        park.registerAttraction(ride);
        park.registerAttraction(show);

        for (int i = 1; i <= 5; i++) {
            ride.addVisitor(new Visitor("800" + i, "Ride Visitor " + i, 20 + i, "Adult"));
        }
        for (int i = 1; i <= 3; i++) {
            show.addVisitor(new Visitor("810" + i, "Show Visitor " + i, 30 + i, "Adult"));
        }

        ExecutorService executor = Executors.newFixedThreadPool(2);

        Future<Integer> rideFuture = executor.submit(new Callable<Integer>() {
            @Override
            public Integer call() {
                int total = 0;
                for (int i = 0; i < 3; i++) {
                    total += park.runCycleForAttraction(ride);
                }
                return total;
            }
        });

        Future<Integer> showFuture = executor.submit(new Callable<Integer>() {
            @Override
            public Integer call() {
                int total = 0;
                for (int i = 0; i < 3; i++) {
                    total += park.runCycleForAttraction(show);
                }
                return total;
            }
        });

        try {
            int rideTotal = rideFuture.get();
            int showTotal = showFuture.get();
            System.out.println("Ride served in its thread: " + rideTotal);
            System.out.println("Show served in its thread: " + showTotal);
        } catch (InterruptedException exception) {
            System.out.println("The concurrent demonstration was interrupted.");
            Thread.currentThread().interrupt();
        } catch (ExecutionException exception) {
            System.out.println("A concurrent task failed: " + exception.getMessage());
        }

        executor.shutdown();
        try {
            executor.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException exception) {
            System.out.println("Waiting for the thread pool was interrupted.");
            Thread.currentThread().interrupt();
        }

        System.out.println("Final park-wide total: " + park.getTotalVisitorsServed());
    }

    /**
     * Prints a comparison between an original attraction and its loaded copy.
     *
     * @param loaded   the park loaded from the file
     * @param original the original attraction
     */
    private static void printAttractionComparison(Park loaded, Attraction original) {
        Attraction copy = loaded.findAttraction(original.getId());
        if (copy == null) {
            System.out.println("  Missing loaded attraction: " + original.getId());
            return;
        }

        String originalOperator = original.getOperator() == null
                ? "None" : original.getOperator().getName();
        String loadedOperator = copy.getOperator() == null
                ? "None" : copy.getOperator().getName();

        boolean matches = originalOperator.equals(loadedOperator)
                && original.getWaitingCount() == copy.getWaitingCount()
                && original.getHistoryCount() == copy.getHistoryCount()
                && original.getCyclesRun() == copy.getCyclesRun();

        System.out.println("  Compare " + original.getName() + ":");
        System.out.println("    Operator: " + originalOperator + " / " + loadedOperator);
        System.out.println("    Waiting: " + original.getWaitingCount()
                + " / " + copy.getWaitingCount());
        System.out.println("    History: " + original.getHistoryCount()
                + " / " + copy.getHistoryCount());
        System.out.println("    Cycles: " + original.getCyclesRun()
                + " / " + copy.getCyclesRun());
        System.out.println("    Match: " + matches);
    }

    /**
     * Creates a small corrupt file for the Part 7 error-handling demonstration.
     *
     * @param fileName the file to create
     */
    private static void createCorruptFile(String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write("THIS_IS_NOT_A_VALID_RECORD");
            writer.newLine();
            writer.write("STAFF;9001;Alex Green;30;Ride Operator");
            writer.newLine();
            writer.write("ATTRACTION;RIDE;R101;Broken Ride;two;0;-");
            writer.newLine();
            writer.write("ATTRACTION;SHOW;S201;Valid Show;3;0;-");
            writer.newLine();
            System.out.println("Created corrupt test file: " + fileName);
        } catch (IOException exception) {
            System.out.println("Could not create " + fileName + ": "
                    + exception.getMessage());
        }
    }
}
