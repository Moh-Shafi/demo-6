package task1;

/**
 * The Station class represents a VERTEX (node) in the graph.
 *
 * In the context of the Railway Graph, each Station is a train station
 * with a unique code, name, and city. A vertex is the fundamental component
 * of a graph G = (V, E), where V is the set of all vertices.
 *
 * Attributes:
 *   - code: Unique station code (e.g. "SBY", "MLG"). Used as the key in HashMap.
 *   - name: Full station name (e.g. "Surabaya Gubeng").
 *   - city: City where the station is located (e.g. "Surabaya").
 *
 * Why this class exists:
 *   - To separate station data from graph logic, making the code more structured.
 *   - To make it easy to add station attributes in the future without changing graph logic.
 *
 * Usage:
 *   Station s = new Station("SBY", "Surabaya Gubeng", "Surabaya");
 *   System.out.println(s.getCode()); // "SBY"
 */
public class Station {
    private String code;
    private String name;
    private String city;

    /**
     * Constructor to create a new Station object.
     *
     * @param code Unique station code (identifier)
     * @param name Full station name
     * @param city City where the station is located
     */
    public Station(String code, String name, String city) {
        this.code = code;
        this.name = name;
        this.city = city;
    }

    /**
     * Returns the unique station code.
     * @return station code as String
     */
    public String getCode() {
        return code;
    }

    /**
     * Returns the full station name.
     * @return station name as String
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the city where the station is located.
     * @return city name as String
     */
    public String getCity() {
        return city;
    }

    /**
     * String representation of the Station.
     * Format: "SBY - Surabaya Gubeng (Surabaya)"
     * Used when calling System.out.println(station).
     */
    @Override
    public String toString() {
        return String.format("%s - %s (%s)", code, name, city);
    }

    /**
     * Compares two Station objects based on their unique code.
     * Required so that Station can be used as a key in HashMap/HashSet
     * and comparison is based on code, not memory reference.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Station station = (Station) obj;
        return code.equals(station.code);
    }

    /**
     * Hash code based on the station code.
     * Consistent with equals(): two Stations with the same code have the same hashCode.
     * Important for HashMap and HashSet performance.
     */
    @Override
    public int hashCode() {
        return code.hashCode();
    }
}
