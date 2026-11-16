package StationsProject;

import java.io.Serial;
import java.io.Serializable;

/**
 * Package-private immutable data class representing a single stop of a journey
 * at a specific station, holding arrival and departure times as well as its index
 * within the journey.
 *
 * Space complexity: O(1)
 */
final class StopClass implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private final Journey journey;
    private final Station station;
    private final int position;
    private final String arrival;
    private final String departure;

    /**
     * Constructs a new StopClass instance.
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @param journey   the journey to which this stop belongs
     * @param station   the station of this stop
     * @param position  the 0-based index of this stop within the journey
     * @param arrival   the arrival time in HH:mm format (null if first stop)
     * @param departure the departure time in HH:mm format (null if last stop)
     */
    StopClass(Journey journey, Station station, int position, String arrival, String departure) {
        this.journey = journey;
        this.station = station;
        this.position = position;
        this.arrival = arrival;
        this.departure = departure;
    }

    /**
     * Returns the journey associated with this stop.
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @return the Journey instance
     */
    Journey journey()  { return journey; }

    /**
     * Returns the station associated with this stop.
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @return the Station instance
     */
    Station station()  { return station; }

    /**
     * Returns the index of this stop within its journey.
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @return the 0-based stop position in the journey
     */
    int position()     { return position; }

    /**
     * Returns the arrival time at this stop.
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @return the arrival time in HH:mm format, or null if first stop
     */
    String arrival()   { return arrival; }

    /**
     * Returns the departure time from this stop.
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @return the departure time in HH:mm format, or null if last stop
     */
    String departure() { return departure; }
}