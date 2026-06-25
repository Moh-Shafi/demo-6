package task2;

import task1.RailwayGraph;
import task1.Route;

import java.util.*;

/**
 * The BFS (Breadth-First Search) class is part of Task 2: Traversal & Pathfinding.
 *
 * BFS is a graph traversal algorithm that explores vertices LEVEL BY LEVEL,
 * starting from the source vertex, then all direct neighbors (level 1), then
 * neighbors of neighbors (level 2), and so on.
 *
 * DATA STRUCTURES USED:
 *   - Queue (FIFO): Stores vertices to be visited next.
 *     The first vertex added is the first to be processed (First In First Out).
 *   - Set<String> visited: Stores visited vertices to prevent repeated visits
 *     and infinite loops (especially in graphs with cycles).
 *   - Map<String, String> parentMap (for findPathBFS): Stores the parent vertex
 *     of each vertex, used to reconstruct the path.
 *
 * TIME COMPLEXITY: O(V + E)
 *   - Each vertex is visited exactly once.
 *   - Each edge is examined at most once per direction.
 *
 * WHY BFS FOR SHORTEST PATH?
 *   - On UNWEIGHTED graphs, BFS guarantees the shortest path in terms of EDGE/STOP count.
 *   - Because BFS explores level by level, a vertex discovered earlier
 *     necessarily has the fewest hops from the source.
 *
 * USAGE:
 *   BFS.bfsTraversal(graph, "SBY");                    // Print traversal order
 *   List<String> path = BFS.findPathBFS(graph, "JEM", "YOG");  // Find path
 */
public class BFS {

    /**
     * Performs BFS traversal from a starting station and prints the visit order.
     *
     * Algorithm flow:
     *   1. Add startCode to the queue and mark it as visited.
     *   2. While the queue is not empty:
     *      a. Remove the vertex from the front of the queue (poll).
     *      b. Print that vertex.
     *      c. For each unvisited neighbor:
     *         - Mark it as visited.
     *         - Add it to the back of the queue.
     *   3. Repeat until the queue is empty.
     *
     * @param graph     The RailwayGraph object to traverse
     * @param startCode Starting station code (entry point)
     */
    public static void bfsTraversal(RailwayGraph graph, String startCode) {
        if (!graph.getAllStations().containsKey(startCode)) {
            System.out.println("Start station not found.");
            return;
        }

        // FIFO queue storing vertices to be processed
        Queue<String> queue = new LinkedList<>();
        // Set to track visited vertices
        Set<String> visited = new HashSet<>();

        queue.add(startCode);
        visited.add(startCode);

        System.out.println("BFS traversal order starting from " + startCode + ":");
        while (!queue.isEmpty()) {
            // Remove vertex from the front of the queue (FIFO)
            String current = queue.poll();
            System.out.print(current + " ");

            // Check all neighbors of the current vertex
            for (Route route : graph.getConnections(current)) {
                String neighbor = route.getDestination();
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    /**
     * Finds the shortest path (fewest stops) between two stations using BFS.
     *
     * Algorithm flow:
     *   1. Initialize queue, visited set, and parentMap.
     *   2. Add start to queue, mark visited, set parent to null.
     *   3. While queue is not empty:
     *      a. Remove vertex from the front of the queue.
     *      b. If vertex == end, reconstruct the path from parentMap.
     *      c. For each unvisited neighbor:
     *         - Mark visited, record parent, add to queue.
     *   4. If queue is empty and end was not found, return empty list.
     *
     * parentMap stores: neighbor -> parent (the vertex that discovered this neighbor).
     * This allows path reconstruction from end back to start.
     *
     * @param graph The RailwayGraph object
     * @param start Source station code
     * @param end   Destination station code
     * @return List<String> path from start to end, or empty list if none exists
     */
    public static List<String> findPathBFS(RailwayGraph graph, String start, String end) {
        if (!graph.getAllStations().containsKey(start) || !graph.getAllStations().containsKey(end)) {
            System.out.println("One or both stations not found.");
            return Collections.emptyList();
        }

        Queue<String> queue = new LinkedList<>();
        // parentMap: neighbor -> parent (who discovered this neighbor)
        Map<String, String> parentMap = new HashMap<>();
        Set<String> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);
        parentMap.put(start, null);

        while (!queue.isEmpty()) {
            String current = queue.poll();

            // If destination is reached, reconstruct the path
            if (current.equals(end)) {
                return reconstructPath(parentMap, start, end);
            }

            for (Route route : graph.getConnections(current)) {
                String neighbor = route.getDestination();
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    // Record parent: this neighbor was discovered from current
                    parentMap.put(neighbor, current);
                    queue.add(neighbor);
                }
            }
        }
        return Collections.emptyList();
    }

    /**
     * Reconstructs the path from end to start using parentMap,
     * then reverses the order to produce start -> end.
     *
     * Example: parentMap = {SBY:null, MLG:SBY, MAD:MLG, YOG:MAD}
     * Reconstruction from YOG: YOG -> MAD -> MLG -> SBY
     * After reverse: SBY -> MLG -> MAD -> YOG
     *
     * @param parentMap Map storing child -> parent relationships
     * @param start     Source station code
     * @param end       Destination station code
     * @return List<String> path from start to end
     */
    private static List<String> reconstructPath(Map<String, String> parentMap, String start, String end) {
        List<String> path = new ArrayList<>();
        String current = end;
        // Trace from end back to start via the parent chain
        while (current != null) {
            path.add(current);
            current = parentMap.get(current);
        }
        // Reverse the order: from start -> end
        Collections.reverse(path);
        return path;
    }
}
