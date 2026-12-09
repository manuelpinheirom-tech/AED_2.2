package StationsProject;
import java.io.Serializable;

/**
 * Interface defining the operations for a Journey, extending read-only information
 * with stop manipulation, search, and comparison capabilities.
 */
public interface Journey extends JourneyInfo, Serializable {

    /**
     * Returns the insertion order position of this journey in the network.
     *
     * @return the insertion index of the journey
     */
    int getPosition();

    /**
     * Returns the total number of stops in this journey.
     *
     * @return the number of stops
     */
    int getStopsNumber();

    /**
     * Returns the stop record at the specified index in the journey's stop sequence.
     *
     * @param index the index of the stop within this journey
     * @return the StopClass at the given index
     */
    StopClass stopAtIdx(int index);

    /**
     * Searches for a stop at the given destination station occurring strictly after
     * the specified stop index in this journey.
     *
     * @param station the destination station to find
     * @param index   the starting index after which the search is performed
     * @return the StopClass corresponding to the destination station, or null if not found
     */
    StopClass stopsAfter(Station station, int index);

    /**
     * Finds and returns the stop record matching the given station name (case-insensitive).
     *
     * @param stop the name of the station to search for
     * @return the matching StopClass, or null if the journey does not stop at that station
     */
    StopClass findStop(String stop);

    /**
     * Finds the index of the given station within this journey's stops, starting from
     * the specified index.
     *
     * @param station the station to search for
     * @param from    the index in the journey's stops array from which to start searching
     * @return the index of the station in this journey, or -1 if not found
     */
    int indexOf(Station station, int from);


    /**
     * Adds the first stop of the journey (with no arrival time).
     *
     * @param station   the origin station
     * @param departure the departure time from the first station
     */
    void addFirstStop(Station station, String departure);

    /**
     * Adds an intermediate stop to the journey.
     *
     * @param station   the intermediate station
     * @param arrival   the arrival time at this station
     * @param departure the departure time from this station
     */
    void addStop(Station station, String arrival, String departure);

    /**
     * Adds the final stop of the journey (with no departure time).
     *
     * @param station the destination station
     * @param arrival the arrival time at the last station
     */
    void addLastStop(Station station, String arrival);

    /**
     * Compares this journey with another journey for a trip between origin and destination,
     * ordering by fewest stops, earliest arrival time, earliest departure time, and
     * earliest insertion order.
     *
     * @param other       the other journey to compare against
     * @param origin      the origin station of the trip
     * @param destination the destination station of the trip
     * @return a negative integer, zero, or a positive integer as this journey is preferred over,
     *         equal to, or less preferred than the other journey
     */
    int compareTo(Journey other, Station origin, Station destination);
}