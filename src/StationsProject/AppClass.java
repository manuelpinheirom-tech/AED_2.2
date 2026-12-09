package StationsProject;

import dataStructures.*;
import dataStructures.exceptions.*;

import java.io.*;
/**
 * Implementation of the transportation network.
 *
 * Space complexity: O(S + P). The hash table of stations takes O(S), the one of
 * journeys O(J), each journey stores its n stops (O(P) in total) and each station
 * keeps the ordered departures that leave it (also O(P) in total).
 *
 * h: height of the departures structure of a station (O(log J) if balanced,
 * O(J) in the worst case of an unbalanced tree).
 */
public class AppClass implements App, Serializable {
    private final Map<String, Station> stations;
    private final Map<String, Journey> journeys;
    private int journeyIndex;

    @Serial
    private static final long serialVersionUID = 1L;

    private static final String MIN_TIME = "00:00";
    private static final int UNREACHABLE = -1;
    private static final int NO_JOURNEYS = -1;
    private static final int MIN_HOUR = 0;
    private static final int MIN_MINUTE = 0;
    private static final int MAX_HOUR = 23;
    private static final int MAX_MINUTE = 59;


    /**
     * Time complexity: Best/Worst O(1) (creates two empty tables).
     */
    public AppClass() {
        this.journeyIndex = NO_JOURNEYS;
        stations = new SepChainHashTable<>();
        journeys = new SepChainHashTable<>();
    }

    /**
     * Time complexity: Best/Worst O(S + P): the whole object graph is written.
     */
    public void saveApp(App app, String SERIAL_FILE) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SERIAL_FILE))) {
            oos.writeObject(app);
            oos.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Time complexity: Best O(1) expected, Worst O(S) (rehash or long chain).
     * The position of the station is stations.size(), obtained in O(1).
     */
    @Override
    public void addStation(String station) {
        stations.put(station.toLowerCase(), new StationClass(station, stations.size()));
    }

    /**
     * Time complexity: Best O(1) (file does not exist, exception thrown);
     * Worst O(S + P) (deserialization of the whole network).
     */
    public static App restoreApp(String SERIAL_FILE) {
        File file = new File(SERIAL_FILE);
        if (!file.exists()) {
            throw new NoSuchElementException();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (AppClass) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new NoSuchElementException();
        }
    }

    /**
     * Time complexity: Best O(1) expected (identifier already exists);
     * Worst O(J + n): a lookup and an insertion in the table (O(J) with collisions)
     * plus the creation of the journey, O(n).
     */
    @Override
    public void addJourney(String id, int stationNumber) throws ElementAlreadyExistsException {
        String key = id.toLowerCase();
        if (journeys.get(key) != null)
            throw new ElementAlreadyExistsException();
        journeyIndex++;
        Journey journey = new JourneyClass(id, stationNumber, journeyIndex);
        journeys.put(key, journey);
    }

    /**
     * Time complexity: Best O(1) expected; Worst O(S + J) (a lookup in each table
     * with long chains). Adding the stop is O(1).
     */
    @Override
    public void addStop(String id, String station, String arrival, String departure) {
        Journey journey = journeys.get(id.toLowerCase());
        Station s = stations.get(station.toLowerCase());
        journey.addStop(s, arrival, departure);
    }

    /**
     * Time complexity: Best O(1) expected; Worst O(S + J).
     */
    @Override
    public void addFirstStop(String id, String station, String departure) {
        Journey journey = journeys.get(id.toLowerCase());
        Station s = stations.get(station.toLowerCase());
        journey.addFirstStop(s, departure);
    }

    /**
     * Time complexity: Best/Worst O(n * h): the lookups cost O(1) expected and
     * updateDepartures dominates.
     */
    @Override
    public void addLastStop(String id, String station, String arrival) {
        Journey journey = journeys.get(id.toLowerCase());
        Station s = stations.get(station.toLowerCase());
        journey.addLastStop(s, arrival);
        updateDepartures(journey);
    }

    /**
     * Registers the n - 1 departures of the journey in their stations.
     * Time complexity: Best/Worst O(n * h): n - 1 insertions, each O(h).
     */
    private static void updateDepartures(Journey journey) {
        for(int i = 0; i < journey.getStopsNumber() -1; i++) {
            StopClass stop = journey.stopAtIdx(i);
            stop.station().addDeparture(stop);
        }
    }

    /**
     * Time complexity: Best O(1) (no journeys, or unknown identifier);
     * Worst O(J + n * h): removal from the table plus n - 1 removals of departures.
     */
    @Override
    public void removeJourney(String id) throws NoSuchElementException {
        if (journeyIndex ==  NO_JOURNEYS)
            throw new NoSuchElementException();
        Journey journey = journeys.remove(id.toLowerCase());
        if(journey == null)
            throw new NoSuchElementException();
        for(int i = 0; i < journey.getStopsNumber() -1 ; i++) {
            StopClass stop = journey.stopAtIdx(i);
            stop.station().removeDeparture(stop);
        }
    }

    /**
     * Time complexity: Best O(1) expected (invalid station/time/order, or empty
     * network); otherwise see getJourneyEarly. The validations are O(1) expected.
     */
    @Override
    public JourneyInfo findJourney(String origin, String destination, String time) throws InvalidStationException, InvalidTimeException, StationsOrderException, NoSuchElementException {
        Station originStation = stations.get(origin.toLowerCase());
        Station destinationStation = stations.get(destination.toLowerCase());
        if (originStation == null || destinationStation == null)
            throw new InvalidStationException();
        if (invalidTime(time))
            throw new InvalidTimeException();
        if (originStation.getPosition() >= destinationStation.getPosition())
            throw new StationsOrderException();
        if (journeys.isEmpty())
            return null;
        else {
            return getJourneyEarly(originStation, destinationStation, time);
        }
    }

    /**
     * Time complexity: Best O(h + T_sa), Worst O(h + D * T_sa).
     * Locating the first departure at or after the time costs O(h); then the
     * departures are traversed in order and the search ends at the first journey
     * that reaches the destination.
     */
    private JourneyInfo getJourneyEarly(Station originStation, Station destinationStation, String time) {
        Iterator<Map.Entry<DepartureKey, StopClass>> it = originStation.departuresFrom(time);
        while (it.hasNext()) {
            StopClass originStop = it.next().value();
            if (originStop.journey().stopsAfter(destinationStation, originStop.position()) != null) {
                return originStop.journey();
            }
        }
        return null;
    }

    /**
     * Time complexity: Best O(1) expected (error or empty network); otherwise see
     * getJourneyWithMinStops. The validations are O(1) expected.
     */
    @Override
    public JourneyInfo findJourneyMinStops(String origin, String destination, String minTime, String maxTime) throws InvalidStationException, InvalidTimeException, InvalidIntervalException, StationsOrderException, NoSuchElementException {
        Station originStation = stations.get(origin.toLowerCase());
        Station destinationStation = stations.get(destination.toLowerCase());
        if (originStation == null || destinationStation == null)
            throw new InvalidStationException();
        if (invalidTime(minTime) || invalidTime(maxTime))
            throw new InvalidTimeException();
        if (minTime.compareTo(maxTime) > 0)
            throw new InvalidIntervalException();
        if (originStation.getPosition() >= destinationStation.getPosition())
            throw new StationsOrderException();
        if (journeys.isEmpty())
            return null;
        else {
            return getJourneyWithMinStops(originStation, destinationStation, minTime, maxTime);
        }
    }

    /**
     * Time complexity: Best O(h) (no departure in the interval);
     * Worst O(h + K * T_sa): all the K departures in the interval are examined, each
     * checking reachability in T_sa = O(log S) and comparing against the best stops in O(1).
     */
    private static JourneyInfo getJourneyWithMinStops(Station originStation, Station destinationStation, String minTime, String maxTime) {
        Iterator<Map.Entry<DepartureKey, StopClass>> it = originStation.departuresFrom(minTime);
        Journey bestJourney = null;
        StopClass bestOrigin = null;
        StopClass bestDest = null;
        while (it.hasNext()) {
            StopClass originStop = it.next().value();
            if (originStop.departure().compareTo(maxTime) > 0)
                break;

            Journey candidate = originStop.journey();
            StopClass destStop = candidate.stopsAfter(destinationStation, originStop.position());
            if (destStop != null && (bestJourney == null
                    || JourneyClass.compareStops(candidate, originStop, destStop, bestJourney, bestOrigin, bestDest) < 0)) {
                bestJourney = candidate;
                bestOrigin = originStop;
                bestDest = destStop;
            }
        }
        return bestJourney;
    }


    /**
     * Time complexity: Best O(1) expected (error); otherwise see bfsMinTransfers.
     */
    @Override
    public int minTransfers(String origin, String destination)
            throws InvalidStationException, StationsOrderException {
        Station originStation = stations.get(origin.toLowerCase());
        Station destinationStation = stations.get(destination.toLowerCase());
        if (originStation == null || destinationStation == null)
            throw new InvalidStationException();
        if (originStation.getPosition() >= destinationStation.getPosition())
            throw new StationsOrderException();
        return findMinTransfers(originStation, destinationStation);
    }

    /**
     * Computes the minimum number of transfers needed to travel from origin to
     * destination using a breadth-first search (BFS) by transfer level.
     *
     * Time complexity: Best O(h) (the first departure from origin reaches destination
     * on its next stop); Worst O(S * h + P) expected (each visited station calls
     * departuresFrom in O(h), and each stop of each journey is scanned at most once
     * due to boardedAt pruning; O(S * h + P * (S + J)) with hash collisions).
     */
    private static int findMinTransfers(Station origin, Station destination) {
        Map<Integer, Integer> visitedStations = new SepChainHashTable<>();
        Map<Integer, Integer> boardedAt = new SepChainHashTable<>();

        Queue<Station> queue = new QueueInList<>();
        queue.enqueue(origin);
        visitedStations.put(origin.getPosition(), origin.getPosition());
        int transfers = 0;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for(int i = 0; i < levelSize; i++) {
                Station station = queue.dequeue();
                Iterator<Map.Entry<DepartureKey, StopClass>> it = station.departuresFrom(MIN_TIME);
                while (it.hasNext()) {
                    StopClass boarding = it.next().value();
                    Journey journey = boarding.journey();
                    int jPos = journey.getPosition();

                    Integer previous = boardedAt.get(jPos);
                    if (previous != null && previous <= boarding.position())
                        continue;

                    int upTo = (previous == null) ? journey.getStopsNumber() - 1 : previous;
                    boardedAt.put(jPos, boarding.position());

                    for (int k = boarding.position() + 1; k <= upTo; k++) {
                        Station s = journey.stopAtIdx(k).station();
                        if (s.getPosition() == destination.getPosition())
                            return transfers;
                        if (s.getPosition() > destination.getPosition())
                            break;
                        if (visitedStations.get(s.getPosition()) == null) {
                            visitedStations.put(s.getPosition(), s.getPosition());
                            queue.enqueue(s);
                        }
                    }

                }
            }
            transfers ++;

        }
        return UNREACHABLE;
    }


    /**
     * Time complexity: Best/Worst O(1): the string has a fixed length of 5.
     */
    private static boolean invalidTime(String time) {
        if (time == null || time.length() != 5 || time.charAt(2) != ':') return true;
        int h1 = time.charAt(0) - '0';
        int h2 = time.charAt(1) - '0';
        int m1 = time.charAt(3) - '0';
        int m2 = time.charAt(4) - '0';
        if (h1 < 0 || h1 > 9 || h2 < 0 || h2 > 9 || m1 < 0 || m1 > 9 || m2 < 0 || m2 > 9)
            return true;
        int h = h1 * 10 + h2;
        int m = m1 * 10 + m2;
        return h > MAX_HOUR || m > MAX_MINUTE;
    }
}