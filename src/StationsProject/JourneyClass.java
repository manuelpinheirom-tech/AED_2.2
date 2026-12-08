package StationsProject;

import java.io.Serial;
import java.io.Serializable;

/**
 * Implementation of the Journey interface representing a scheduled vehicle run
 * along the transportation line.
 *
 * Space complexity: O(S), where S is the number of stops in the journey
 */
public class JourneyClass implements Journey, Serializable {
    private final String id;
    private final int position;
    private final StopClass[] stops;
    private final int stopsNumber;

    @Serial
    private static final long serialVersionUID = 1L;

    private int stopIdx;

    /**
     * Constructs a new JourneyClass with the specified identifier, number of stops,
     * and insertion position.
     * <p>
     * Time complexity: Best case: O(S), Worst case: O(S), where S is stationNumber (array allocation)
     *
     * @param id            the unique identifier of the journey
     * @param stationNumber the total number of stops in this journey
     * @param position      the insertion order index of the journey
     */
    public JourneyClass(String id, int stationNumber, int position) {
        this.id = id;
        this.position = position;
        this.stops = new StopClass[stationNumber];
        this.stopsNumber = stationNumber;
        this.stopIdx = -1;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(log S), where S is the number of stops in the journey
     */
    @Override
    public StopClass stopsAfter(Station destination, int position) {
        int idx = indexOf(destination, position + 1);
        return (idx == -1) ? null : stops[idx];
    }


    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @Override
    public String getId() {
        return id;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(S), where S is the number of stops in the journey
     */
    @Override
    public String getRealName(String name) {
        StopClass stop = findStop(name);
        return stop.station().getName();
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(S), where S is the number of stops in the journey
     */
    @Override
    public String getDepartureTime(String stop) {
        return findStop(stop).departure();
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(S), where S is the number of stops in the journey
     */
    @Override
    public String getArrivalTime(String stop) {
        return findStop(stop).arrival();
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(S), where S is the number of stops in the journey
     */
    @Override
    public StopClass findStop(String stop) {
        for (int i = 0; i < stopsNumber; i++) {
            if (stops[i] != null) {
                if (stops[i].station().getName().equalsIgnoreCase(stop)) {
                    return stops[i];
                }
            }
        }
        return null;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @Override
    public int getStopsNumber() {
        return stopsNumber;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(log S), where S is the number of stops in the journey
     */
    public int indexOf(Station station, int from) {
        int bot = from;
        int top = this.stopsNumber - 1;
        int pos = station.getPosition();
        while (bot <= top) {
            int mid = bot + (top - bot) / 2;
            int p = stops[mid].station().getPosition();
            if (p == pos) return mid;
            if (p < pos) bot = mid + 1;
            else top = mid - 1;
        }
        return -1;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @Override
    public void addFirstStop(Station station, String departure) {
        addStop(station, null, departure);
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @Override
    public void addStop(Station station, String arrival, String departure) {
        stopIdx++;
        stops[stopIdx] = new StopClass(this, station, this.stopIdx, arrival, departure);
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @Override
    public void addLastStop(Station station, String arrival) {
        addStop(station, arrival, null);
    }


    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @Override
    public int getPosition() {
        return position;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @Override
    public StopClass stopAtIdx(int index) {
        return stops[index];
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(S), where S is the number of stops in the journey
     */
    @Override
    public int getStopsBetween(String origin, String destination) {
        StopClass originStop = findStop(origin);
        StopClass destinationStop = findStop(destination);
        return destinationStop.position() - originStop.position();
    }

    /**
     * Compares two journey segments with already-resolved origin and destination stops.
     * <p>
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    static int compareStops(Journey j1, StopClass o1, StopClass d1,
                            Journey j2, StopClass o2, StopClass d2) {
        int cmp = Integer.compare(d1.position() - o1.position(), d2.position() - o2.position());
        if (cmp != 0) return cmp;
        cmp = d1.arrival().compareTo(d2.arrival());
        if (cmp != 0) return cmp;
        cmp = o1.departure().compareTo(o2.departure());
        if (cmp != 0) return cmp;
        return Integer.compare(j1.getPosition(), j2.getPosition());
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(log S1 + log S2), where S1 and S2 are the
     * number of stops in this journey and the other journey, respectively
     */
    @Override
    public int compareTo(Journey other, Station origin, Station destination) {
        int o1Idx = this.indexOf(origin, 0);
        StopClass o1 = this.stopAtIdx(o1Idx);
        StopClass d1 = this.stopAtIdx(this.indexOf(destination, o1Idx + 1));
        int o2Idx = other.indexOf(origin, 0);
        StopClass o2 = other.stopAtIdx(o2Idx);
        StopClass d2 = other.stopAtIdx(other.indexOf(destination, o2Idx + 1));
        return compareStops(this, o1, d1, other, o2, d2);
    }

}