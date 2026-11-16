package StationsProject;

/**
 * Read-only interface providing access to basic information and schedules of a Journey.
 */
public interface JourneyInfo {

    /**
     * Returns the unique identifier of the journey with its original capitalization.
     *
     * @return the journey identifier
     */
    String getId();

    /**
     * Returns the original capitalization of a station name served by this journey.
     *
     * @param name the station name (case-insensitive)
     * @return the station name with its original capitalization
     */
    String getRealName(String name);

    /**
     * Returns the departure time of this journey at the specified station.
     *
     * @param station the name of the station (case-insensitive)
     * @return the departure time in HH:mm format, or null if it is the last stop
     */
    String getDepartureTime(String station);

    /**
     * Returns the arrival time of this journey at the specified station.
     *
     * @param station the name of the station (case-insensitive)
     * @return the arrival time in HH:mm format, or null if it is the first stop
     */
    String getArrivalTime(String station);

    /**
     * Returns the number of stops between the origin station and the destination station.
     *
     * @param origin      the name of the origin station (case-insensitive)
     * @param destination the name of the destination station (case-insensitive)
     * @return the number of stops between origin and destination
     */
    int getStopsBetween(String origin, String destination);

}