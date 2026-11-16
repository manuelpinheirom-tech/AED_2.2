package StationsProject;

import java.io.Serial;
import java.io.Serializable;

/**
 * Record representing a composite key used to order journeys by departure time
 * and insertion index.
 *
 * Space complexity: O(1)
 *
 * @param departure the departure time in HH:mm format
 * @param index     the insertion order index of the journey
 */
public record DepartureKey(String departure, int index) implements Comparable<DepartureKey>, Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Compares this DepartureKey with another DepartureKey first by departure time
     * lexicographically, and then by insertion index in case of a tie.
     *
     * Time complexity: Best case: O(1), Worst case: O(1) (strings have fixed length 5)
     *
     * @param other the other DepartureKey to compare against
     * @return a negative integer, zero, or a positive integer as this key is less than,
     *         equal to, or greater than the specified key
     */
    @Override
    public int compareTo(DepartureKey other) {
        int byDeparture = this.departure.compareTo(other.departure);
        if (byDeparture != 0) {
            return byDeparture;
        }
        return Integer.compare(index, other.index);
    }

}