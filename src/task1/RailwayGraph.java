package task1;

import java.util.*;

/**
 * The RailwayGraph class is the core of Task 1: building the graph structure
 * using an Adjacency List.
 *
 * This graph is an UNDIRECTED WEIGHTED GRAPH, meaning:
 *   - Each edge has no direction (bidirectional / two-way).
 *   - Each edge has weights (distance, travelTime, fare).
 *
 * DATA STRUCTURES USED:
 *   1. Map<String, Station> stations
 *      - Stores details of each vertex (station) with its code as the key.
 *      - O(1) lookup by station code.
 *
 *   2. Map<String, List<Route>> adjacencyList
 *      - Adjacency List: each station maps to a list of its neighboring Routes.
 *      - Efficient for sparse graphs (number of edges is much smaller than V^2).
 *      - Adding and removing edges is O(1) amortized.
 *
 * WHY ADJACENCY LIST (not Adjacency Matrix)?
 *   - Adjacency Matrix uses a V x V array which wastes memory for sparse graphs.
 *   - Adjacency List only stores existing edges, saving memory.
 *   - Suitable for real-world graphs like railway networks where not every
 *     station is directly connected to every other station.
 *
 * USAGE:
 *   RailwayGraph graph = new RailwayGraph();
 *   graph.addStation("SBY", "Surabaya Gubeng", "Surabaya");
 *   graph.addRoute("SBY", "MLG", 95, 120, 120000);
 *   graph.printGraph();
 */
public class RailwayGraph {
    // Stores vertex (Station) details by unique code
    private final Map<String, Station> stations;

    // Adjacency List: station code -> list of Routes to neighboring stations
    private final Map<String, List<Route>> adjacencyList;

    /**
     * Constructor: initializes empty HashMaps for stations and adjacencyList.
     */
    public RailwayGraph() {
        this.stations = new HashMap<>();
        this.adjacencyList = new HashMap<>();
    }

    /**
     * Adds a new station (vertex) to the graph.
     * If a station with the same code already exists, the operation is ignored (idempotent).
     *
     * @param code Unique station code (e.g. "SBY")
     * @param name Full station name
     * @param city City where the station is located
     */
    public void addStation(String code, String name, String city) {
        if (!stations.containsKey(code)) {
            stations.put(code, new Station(code, name, city));
            adjacencyList.put(code, new ArrayList<>());
        }
    }

    /**
     * Adds a weighted route (edge) between two stations.
     *
     * Since the graph is UNDIRECTED, the edge is added in both directions:
     *   - source -> destination
     *   - destination -> source
     * This ensures trains can travel both ways on the same route.
     *
     * If either station is not registered, the operation is cancelled with an error message.
     *
     * @param sourceCode      Source station code
     * @param destinationCode Destination station code
     * @param distance        Physical distance (km) - Weight 1
     * @param travelTime      Travel time (minutes) - Weight 2
     * @param fare            Ticket fare (Rp) - Weight 3
     */
    public void addRoute(String sourceCode, String destinationCode, int distance, int travelTime, double fare) {
        if (!stations.containsKey(sourceCode) || !stations.containsKey(destinationCode)) {
            System.out.println("Error: Both stations must exist before adding a route.");
            return;
        }
        adjacencyList.get(sourceCode).add(new Route(destinationCode, distance, travelTime, fare));
        adjacencyList.get(destinationCode).add(new Route(sourceCode, distance, travelTime, fare));
    }

    /**
     * Returns all routes (edges) originating from a given station.
     *
     * @param stationCode Station code
     * @return List<Route> of routes, or empty list if station is not found
     */
    public List<Route> getConnections(String stationCode) {
        return adjacencyList.getOrDefault(stationCode, Collections.emptyList());
    }

    /**
     * Returns the Station object by its code.
     *
     * @param stationCode Station code
     * @return Station object, or null if not found
     */
    public Station getStation(String stationCode) {
        return stations.get(stationCode);
    }

    /**
     * Returns all stations (vertices) in the graph.
     * Used by BFS and DFS algorithms to check station existence.
     *
     * @return Map<String, Station> of all stations
     */
    public Map<String, Station> getAllStations() {
        return stations;
    }

    /**
     * Returns the entire adjacency list.
     * Used for direct access to the internal graph structure.
     *
     * @return Map<String, List<Route>> complete adjacency list
     */
    public Map<String, List<Route>> getAdjacencyList() {
        return adjacencyList;
    }

    /**
     * Removes a station (vertex) and all associated edges.
     *
     * Process:
     *   1. Remove the station from the stations map.
     *   2. Remove its adjacency list entry.
     *   3. Iterate all other stations and remove edges pointing to this station.
     *
     * This is important to maintain graph consistency: no edge should point
     * to a vertex that has been removed.
     *
     * @param code Station code to remove
     */
    public void removeStation(String code) {
        if (!stations.containsKey(code)) return;
        stations.remove(code);
        adjacencyList.remove(code);
        for (List<Route> routes : adjacencyList.values()) {
            routes.removeIf(route -> route.getDestination().equals(code));
        }
    }

    /**
     * Removes a route (edge) between two stations.
     *
     * Since the graph is UNDIRECTED, the edge is removed from both sides:
     *   - Remove edge source -> destination
     *   - Remove edge destination -> source
     *
     * @param sourceCode      Source station code
     * @param destinationCode Destination station code
     */
    public void removeRoute(String sourceCode, String destinationCode) {
        if (adjacencyList.containsKey(sourceCode)) {
            adjacencyList.get(sourceCode).removeIf(route -> route.getDestination().equals(destinationCode));
        }
        if (adjacencyList.containsKey(destinationCode)) {
            adjacencyList.get(destinationCode).removeIf(route -> route.getDestination().equals(sourceCode));
        }
    }

    /**
     * Prints the entire graph in Adjacency List format.
     * Each station is printed along with all routes (edges) connected to it.
     *
     * Output format:
     *   SBY - Surabaya Gubeng (Surabaya)
     *      -> MLG [distance=95 km, time=120 min, fare=Rp 120000.00]
     *      -> MAD [distance=170 km, time=180 min, fare=Rp 210000.00]
     */
    public void printGraph() {
        System.out.println("\n=== Railway Graph (Adjacency List) ===");
        for (String code : adjacencyList.keySet()) {
            System.out.println(stations.get(code));
            for (Route route : adjacencyList.get(code)) {
                System.out.println("   " + route);
            }
        }
    }
}
