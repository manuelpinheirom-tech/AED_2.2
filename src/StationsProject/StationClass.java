package StationsProject;

import dataStructures.*;

import java.io.Serial;
import java.io.Serializable;

/**
 * Implementation of the Station interface storing scheduled departures in a
 * Binary Search Tree ordered by departure time and journey insertion index.
 *
 * Space complexity: O(D), where D is the number of journeys departing from this station
 */
public class StationClass implements Station, Serializable {
    private final String name;
    private final int position;
    private final BSTreeFrom<DepartureKey, StopClass> departures;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Constructs a new StationClass with the given name and position on the line.
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @param name     the name of the station
     * @param position the sequential position of the station along the line
     */
    public StationClass(String name, int position) {
        this.name = name;
        this.position = position;
        this.departures = new BSTreeFrom<>();
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @Override
    public String getName() {
        return this.name;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @Override
    public int getPosition() {
        return this.position;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(D) (average O(log D)), where D is the
     * number of departures stored in this station's BST
     */
    @Override
    public void addDeparture(StopClass stop) {
        DepartureKey key = new DepartureKey(stop.departure(), stop.journey().getPosition());
        departures.put(key, stop);

    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(D) (average O(log D)), where D is the
     * number of departures stored in this station's BST
     */
    @Override
    public void removeDeparture(StopClass stop) {
        DepartureKey key = new DepartureKey(stop.departure(),stop.journey().getPosition());
        departures.remove(key);

    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(D) (average O(log D)), where D is the
     * number of departures stored in this station's BST (to locate the starting node)
     */
    @Override
    public Iterator<Map.Entry<DepartureKey, StopClass>> departuresFrom(String time) {
        return departures.iteratorFrom(new DepartureKey(time, Integer.MIN_VALUE));
    }

}
