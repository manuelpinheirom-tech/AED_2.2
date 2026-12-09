import StationsProject.*;
import StationsProject.App;
import StationsProject.AppClass;

import java.io.*;
import dataStructures.exceptions.*;
import java.util.Scanner;

/**
 * Entry point and command interpreter of the Journey Planner.
 * <p>
 * Space complexity: O(1) auxiliary space. The class only keeps constants and
 * local variables; the network itself is stored in the {@link App} instance.
 * <p>
 * Authors:
 * - Joana Brito, 74082
 * - Manuel Mendes, 74538
 */
public class Main {

    private static final String SERIAL_FILE = "1_.ser";

    /**
     * Program entry point.
     * Time complexity: Best/Worst O(T_load + sum of the cost of all commands).
     */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String lineFile = args.length > 0 ? args[0] : null;
        App app = loadApp(lineFile);
        if (app == null) {
            System.out.print(Message.NO_LINE);
        } else {
            commandInterpreter(in, app);
        }
        in.close();
    }

    /**
     * Reads and executes commands until QUIT, then saves the network.
     * Time complexity: Best O(T_quit) (QUIT is the first command);
     * Worst O(sum of the cost of each command + T_quit).
     * Each command adds O(1) of dispatch overhead.
     */
    private static void commandInterpreter(Scanner in, App app) {
        Command command = Command.fromString(in.nextLine());
        while (command != Command.QUIT) {
            switch (command) {
                case HELP -> help();
                case ADD_JOURNEY -> addJourney(in, app);
                case FIND_JOURNEY -> findJourney(in, app);
                case FIND_JOURNEY_MIN_STOPS -> findJourneyMinStops(in, app);
                case REMOVE_JOURNEY -> removeJourney(in, app);
                case MIN_TRANSFERS -> minTransfers(in, app);
            }
            command = Command.fromString(in.nextLine());
        }
        quit(app);
    }

    /**
     * Prints the list of available commands.
     * Time complexity: Best/Worst O(1).
     */
    private static void help() {
        System.out.print(Message.HELP);
    }

    /**
     * Serializes the network to SERIAL_FILE and prints the farewell message.
     * Time complexity: Best/Worst O(S + J * n_avg), proportional to the size
     * of the serialized network (n_avg = average number of stops per journey).
     */
    private static void quit(App app) {
        app.saveApp(app, SERIAL_FILE);
        System.out.print(Message.QUIT);
    }

    /**
     * Restores the network from SERIAL_FILE; if it does not exist, creates a
     * new one from the line definition file.
     * Time complexity: Best O(size of the serialized network) if the file exists;
     * otherwise O(T_createApp).
     */
    private static App loadApp(String lineFile) {
        try{
            App app = AppClass.restoreApp(SERIAL_FILE);
            System.out.print(Message.RESTORED);
            return app;
        }catch(NoSuchElementException e){
            return createApp(lineFile);
        }
    }

    /**
     * Creates a new network from the line definition file.
     * Time complexity: Best O(1) (null path, returns immediately);
     * Worst O(S * T_addStation).
     */
    private static App createApp(String path) {
        if(path == null) {
            return null;
        }
        try (Scanner file = new Scanner(new File(path))) {
            int n = file.nextInt();
            file.nextLine();
            App app = new AppClass();
            for (int i = 0; i < n; i++) {
                app.addStation(file.nextLine().trim());
            }
            System.out.print(Message.NOT_FOUND);
            System.out.printf(Message.LOADING.toString(), n);
            return app;
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Reads and adds a journey.
     * Time complexity: Best O(1) + O(n) of clearBuffer when the id already exists;
     * Worst O(T_addJourney + n * T_addStop), since the n stops are read and inserted.
     */
    private static void addJourney(Scanner in, App app) {
        String id = in.nextLine().trim();
        int n =  in.nextInt();
        in.nextLine();
        try {
        app.addJourney(id, n);
        app.addFirstStop(id, in.nextLine().trim(), in.nextLine().trim());
        for (int i = 1; i < n - 1; i++) {
            String station = in.nextLine().trim();
            String arrival = in.nextLine().trim();
            String departure = in.nextLine().trim();
            app.addStop(id, station, arrival, departure);
        }
        app.addLastStop(id, in.nextLine().trim(), in.nextLine().trim());
        System.out.print(Message.ADDED);
        } catch (ElementAlreadyExistsException e) {
            System.out.print(Message.ALREADY_EXISTS);
            clearBuffer(in, n * 3 -2);
        }
    }

    /**
     * Executes findJourney and prints the result.
     * Time complexity: Best O(T_findJourney) when the stations or the time are invalid
     * (the error is detected first); Worst O(T_findJourney + n), where n is the number of
     * stops of the returned journey (for formatting the origin and destination stops).
     */
    private static void findJourney(Scanner in, App app) {
        String origin = in.nextLine().trim();
        String destination = in.nextLine().trim();
        String time = in.nextLine().trim();
        try {
            JourneyInfo journey = app.findJourney(origin, destination, time);
            if(journey == null)
                System.out.print(Message.NO_DIRECT_JOURNEY);
            else {
                System.out.printf(Message.JOURNEY.toString() ,
                        journey.getId(),
                        journey.getRealName(origin),
                        journey.getDepartureTime(origin),
                        journey.getRealName(destination),
                        journey.getArrivalTime(destination));
            }
        } catch (InvalidStationException e) {
            System.out.print(Message.INVALID_STATION);
        } catch (InvalidTimeException e) {
            System.out.print(Message.INVALID_TIME);
        } catch (StationsOrderException e) {
            System.out.print(Message.WRONG_ORDER);
        }
    }

    /**
     * Executes findJourneyMinStops and prints the result.
     * Time complexity: Best O(T_findJourneyMinStops) when an error is detected early;
     * Worst O(T_findJourneyMinStops + n), where n is the number of stops of the returned
     * journey (for formatting the endpoints and computing stops between them).
     */
    private static void findJourneyMinStops(Scanner in, App app) {
        String origin = in.nextLine().trim();
        String destination = in.nextLine().trim();
        String intervalStart = in.next().trim();
        String intervalEnd = in.next().trim();
        in.nextLine();
        try {
            JourneyInfo journey = app.findJourneyMinStops(origin, destination, intervalStart, intervalEnd);
            if(journey == null)
                System.out.print(Message.NO_DIRECT_JOURNEY);
            else {
                System.out.printf(Message.JOURNEY_STOPS.toString(),
                        journey.getId(),
                        journey.getRealName(origin),
                        journey.getDepartureTime(origin),
                        journey.getRealName(destination),
                        journey.getArrivalTime(destination),
                        journey.getStopsBetween(origin, destination));
            }
        } catch (InvalidStationException e) {
            System.out.print(Message.INVALID_STATION);
        } catch (InvalidTimeException e) {
            System.out.print(Message.INVALID_TIME);
        } catch (InvalidIntervalException e) {
            System.out.print(Message.INVALID_INTERVAL);
        } catch (StationsOrderException e) {
            System.out.print(Message.WRONG_ORDER);
        }
    }

    /**
     * Removes a journey by id.
     * Time complexity: Best/Worst O(T_removeJourney).
     */
    private static void removeJourney(Scanner in, App app) {
        String id = in.nextLine().trim();
        try {
            app.removeJourney(id);
            System.out.print(Message.REMOVED);
        } catch (NoSuchElementException e) {
            System.out.print(Message.INVALID_JOURNEY);
        }
    }

    /**
     * Executes minTransfers and prints the result.
     * Time complexity: Best O(1) expected (invalid station or wrong order, detected
     * before the search); Worst O(T_minTransfers), the cost of the search in the network.
     */
     private static void minTransfers(Scanner in, App app) {
        String origin = in.nextLine().trim();
        String destination = in.nextLine().trim();
        try {
            int transfers = app.minTransfers(origin, destination);
            if (transfers < 0) System.out.print(Message.UNREACHABLE);
            else System.out.printf(Message.MIN_TRANSFERS.toString(), transfers);
        } catch (InvalidStationException e) {
            System.out.print(Message.INVALID_STATION);
        } catch (StationsOrderException e) {
            System.out.print(Message.WRONG_ORDER);
        }
    }

    /**
     * Discards n input lines.
     * Time complexity: Best/Worst O(n).
     */
    private static void clearBuffer(Scanner in, int n){
        for(int i = 0; i < n; i++){
            in.nextLine();
        }
    }
}