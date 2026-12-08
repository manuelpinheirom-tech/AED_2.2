package StationsProject;

import dataStructures.exceptions.*;

import java.io.Serializable;

/**
 * Transportation network: a single line of stations and the journeys that run on it.
 */
public interface App extends Serializable {

    /**
     * Registers a new journey with the given identifier, still without stops.
     * The stops are then added with addFirstStop, addStop and addLastStop.
     *
     * @param id identifier of the journey (case-insensitive)
     * @param n  number of stops of the journey (n >= 2)
     * @throws ElementAlreadyExistsException if a journey with that identifier exists
     *
     * Time complexity: Best O(1) (identifier already exists); Worst O(J + n).
     * Expected O(n), due to the allocation of the stops of the journey.
     */
    void addJourney(String id, int n) throws ElementAlreadyExistsException;

    /**
     * Removes the journey with the given identifier, including its departures
     * from the stations.
     *
     * @param id identifier of the journey (case-insensitive)
     * @throws NoSuchElementException if there is no journey with that identifier
     *
     * Time complexity: Best O(1) (unknown identifier); Worst O(J + n * h), where h is
     * the height of the departures structure of a station.
     */
    void removeJourney(String id) throws NoSuchElementException;

    /**
     * Finds the journey, without transfers, that departs from the origin at or after
     * the given time with the earliest departure (ties: the oldest journey).
     *
     * @param origin name of the origin station
     * @param destination name of the destination station
     * @param time passenger time (HH:mm)
     * @return the journey found, or null if there is none
     * @throws InvalidStationException if a station does not belong to the line
     * @throws InvalidTimeException    if the time is not valid
     * @throws StationsOrderException  if the origin does not come before the destination
     *
     * Time complexity: Best O(1) (error or empty network); otherwise Best O(h + T_sa)
     * (the first candidate is suitable); Worst O(h + D * T_sa).
     */
    JourneyInfo findJourney(String origin, String destination, String time)
            throws InvalidStationException, InvalidTimeException,
            StationsOrderException, NoSuchElementException;

    /**
     * Finds the journey, without transfers, that departs from the origin within
     * [minTime, maxTime] with the fewest stops (ties: earliest arrival, earliest
     * departure, oldest journey).
     *
     * @param origin      name of the origin station
     * @param destination name of the destination station
     * @param minTime     start of the interval (HH:mm)
     * @param maxTime     end of the interval (HH:mm)
     * @return the journey found, or null if there is none
     * @throws InvalidStationException  if a station does not belong to the line
     * @throws InvalidTimeException     if a time is not valid
     * @throws InvalidIntervalException if minTime is after maxTime
     * @throws StationsOrderException   if the origin does not come before the destination
     *
     * Time complexity: Best O(1) (error or empty network); otherwise Best O(h)
     * (no departure in the interval); Worst O(h + K * T_sa), since stop comparison is O(1).
     */
    JourneyInfo findJourneyMinStops(String origin, String destination, String minTime, String maxTime)
            throws InvalidStationException, InvalidTimeException, InvalidIntervalException,
            StationsOrderException, NoSuchElementException;


    /**
     * Determines the minimum number of transfers needed to travel from the origin to the
     * destination, ignoring all times. Only the connections given by the stored journeys count.
     *
     * @param origin      name of the origin station (case-insensitive)
     * @param destination name of the destination station (case-insensitive)
     * @return the minimum number of transfers, or -1 if the destination is unreachable
     * @throws InvalidStationException if a station does not belong to the line
     * @throws StationsOrderException  if the origin does not come before the destination
     *
     * Time complexity: Best O(1) (error, or the first journey already reaches the destination);
     * Worst O(P + J + S) expected, from a single breadth-first search (P = total stops,
     * J = journeys, S = stations visited).
     */
    int minTransfers(String origin, String destination)
            throws InvalidStationException, StationsOrderException;

    /**
     * Serializes the network to a file.
     *
     * @param app - network to save
     * @param SERIAL_FILE - name of the serialization file
     *
     * Time complexity: Best/Worst O(S + P), proportional to the size of the network.
     */
    void saveApp(App app, String SERIAL_FILE);

    /**
     * Adds an intermediate stop to a journey previously created with addJourney.
     *
     * Time complexity: Best O(1) expected; Worst O(S + J) (collisions in the hash tables).
     */
    void addStop(String id, String station, String arrival, String departure);

    /**
     * Adds the first stop (departure only) to a journey.
     *
     * Time complexity: Best O(1) expected; Worst O(S + J).
     */
    void addFirstStop(String id, String station, String departure);

    /**
     * Adds the last stop (arrival only) and registers the departures of the journey
     * in their stations, making it searchable.
     *
     * Time complexity: Best/Worst O(n * h) (hash lookups are O(1) expected).
     */
    void addLastStop(String id, String station, String arrival);

    /**
     * Adds a station at the end of the line.
     *
     * Time complexity: Best O(1) expected; Worst O(S) (collision or rehash).
     */
    void addStation(String station);




}