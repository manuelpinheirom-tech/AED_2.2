package StationsProject;
import dataStructures.Iterator;
import dataStructures.Map;
import java.io.Serializable;

/**
 * Interface representing a station along the transportation line and managing
 * the departures occurring at this station.
 */
public interface Station extends Serializable{
    /**
     * Returns the name of the station with its original capitalization.
     *
     * @return the station name
     */
    String getName();

    /**
     * Returns the 0-based sequential position of this station along the line.
     *
     * @return the station position on the line
     */
    int getPosition();

    /**
     * Registers a journey departure stop at this station.
     *
     * @param stop the stop record containing departure information
     */
    void addDeparture(StopClass stop);

    /**
     * Removes a journey departure stop from this station.
     *
     * @param stop the stop record to remove
     */
    void removeDeparture(StopClass stop);

    /**
     * Returns an iterator over all departures from this station occurring at or after
     * the specified time, ordered chronologically and by journey insertion order.
     *
     * @param time the minimum departure time in HH:mm format
     * @return an iterator over matching Map entries of DepartureKey and StopClass
     */
    Iterator<Map.Entry<DepartureKey, StopClass>> departuresFrom(String time);
}
