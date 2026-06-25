package task1;

/**
 * The Route class represents a weighted EDGE in the graph.
 *
 * In the context of the Railway Graph, a Route is a railway track connecting
 * two stations. An edge is the E component in graph G = (V, E).
 *
 * Since this is a WEIGHTED GRAPH, each edge has three weight attributes:
 *   - distance: Physical distance between stations in kilometers (Weight 1).
 *   - travelTime: Travel time in minutes (Weight 2).
 *   - fare: Ticket price in Rupiah (Weight 3).
 *
 * The destination attribute stores the destination station code, not a Station
 * object directly. This is done for memory efficiency and easy lookup via HashMap.
 *
 * Why this class exists:
 *   - To store connection information between stations along with its weights.
 *   - To separate edge data from graph logic for better modularity.
 *
 * Usage:
 *   Route r = new Route("MLG", 95, 120, 120000);
 *   System.out.println(r.getDestination()); // "MLG"
 */
public class Route {
    private String destination;
    private int distance;
    private int travelTime;
    private double fare;

    /**
     * Constructor to create a new Route (weighted edge).
     *
     * @param destination  Destination station code
     * @param distance     Physical distance (km) - Weight 1
     * @param travelTime   Travel time (minutes) - Weight 2
     * @param fare         Ticket fare (Rp) - Weight 3
     */
    public Route(String destination, int distance, int travelTime, double fare) {
        this.destination = destination;
        this.distance = distance;
        this.travelTime = travelTime;
        this.fare = fare;
    }

    /**
     * Returns the destination station code.
     * @return destination code as String
     */
    public String getDestination() {
        return destination;
    }

    /**
     * Returns the physical distance between stations.
     * @return distance in kilometers
     */
    public int getDistance() {
        return distance;
    }

    /**
     * Returns the travel time between stations.
     * @return time in minutes
     */
    public int getTravelTime() {
        return travelTime;
    }

    /**
     * Returns the ticket fare for this route.
     * @return fare in Rupiah
     */
    public double getFare() {
        return fare;
    }

    /**
     * String representation of the Route.
     * Format: "-> MLG [distance=95 km, time=120 min, fare=Rp 120000.00]"
     * Used when printing the adjacency list.
     */
    @Override
    public String toString() {
        return String.format("-> %s [distance=%d km, time=%d min, fare=Rp %.2f]",
                destination, distance, travelTime, fare);
    }
}
