package task2;

import task1.RailwayGraph;
import task1.Route;

import java.util.*;

/**
 * The DFS (Depth-First Search) class is part of Task 2: Traversal & Pathfinding.
 *
 * DFS is a graph traversal algorithm that explores one path as deep as possible
 * before returning (backtracking) to explore other paths.
 *
 * STRATEGY: RECURSION (leveraging the system call stack)
 *   - Each recursive call represents one level of depth.
 *   - When a dead end is reached (no unvisited neighbors), the function returns
 *     and goes back to the previous vertex (backtracking).
 *
 * DATA STRUCTURES USED:
 *   - Set<String> visited: Prevents repeated visits and infinite loops.
 *   - List<String> path (for findPathDFS): Stores the current path.
 *   - System call stack: Stores the state of each recursive level (implicit stack).
 *
 * TIME COMPLEXITY: O(V + E)
 *   - Same as BFS, each vertex and edge is processed at most once.
 *
 * DIFFERENCE BETWEEN DFS AND BFS:
 *   - BFS: Level by level, guarantees shortest path (by stops) on unweighted graphs.
 *   - DFS: Deep first, does NOT guarantee shortest path, but is suitable for:
 *     - Cycle detection
 *     - Topological sorting
 *     - Finding all possible paths
 *     - Maze solving
 *
 * USAGE:
 *   DFS.dfsTraversal(graph, "SBY");                   // Print traversal order
 *   List<String> path = DFS.findPathDFS(graph, "JEM", "YOG");  // Find path
 */
public class DFS {

    /**
     * Performs DFS traversal from a starting station and prints the visit order.
     *
     * Algorithm flow:
     *   1. Initialize the visited set.
     *   2. Call dfsUtil recursively starting from startCode.
     *
     * @param graph     The RailwayGraph object to traverse
     * @param startCode Starting station code (entry point)
     */
    public static void dfsTraversal(RailwayGraph graph, String startCode) {
        if (!graph.getAllStations().containsKey(startCode)) {
            System.out.println("Start station not found.");
            return;
        }
        Set<String> visited = new HashSet<>();
        System.out.println("DFS traversal order starting from " + startCode + ":");
        dfsUtil(graph, startCode, visited);
        System.out.println();
    }

    /**
     * Recursive function for DFS traversal.
     *
     * Flow:
     *   1. Mark current as visited and print it.
     *   2. For each unvisited neighbor:
     *      - Call dfsUtil recursively (go deeper).
     *   3. When no unvisited neighbors remain, the function returns (backtracking).
     *
     * The recursion stack works like an explicit stack (LIFO):
     *   - The last vertex called is processed first (deep first).
     *
     * @param graph   The RailwayGraph object
     * @param current The station code being processed
     * @param visited Set of visited vertices
     */
    private static void dfsUtil(RailwayGraph graph, String current, Set<String> visited) {
        visited.add(current);
        System.out.print(current + " ");
        for (Route route : graph.getConnections(current)) {
            String neighbor = route.getDestination();
            if (!visited.contains(neighbor)) {
                // Recurse: go deeper into this neighbor
                dfsUtil(graph, neighbor, visited);
            }
        }
        // When the loop ends (dead end), the function returns automatically (backtrack)
    }

    /**
     * Finds a path between two stations using DFS with recursion.
     *
     * Unlike BFS, DFS does NOT guarantee the shortest path.
     * DFS finds the first path that reaches the destination, which may be longer.
     *
     * Algorithm flow:
     *   1. Initialize visited set and path list.
     *   2. Call dfsPathUtil recursively.
     *   3. If found, return the path. If not, return empty list.
     *
     * @param graph The RailwayGraph object
     * @param start Source station code
     * @param end   Destination station code
     * @return List<String> path from start to end, or empty list if none exists
     */
    public static List<String> findPathDFS(RailwayGraph graph, String start, String end) {
        if (!graph.getAllStations().containsKey(start) || !graph.getAllStations().containsKey(end)) {
            System.out.println("One or both stations not found.");
            return Collections.emptyList();
        }
        Set<String> visited = new HashSet<>();
        List<String> path = new ArrayList<>();
        if (dfsPathUtil(graph, start, end, visited, path)) {
            return path;
        }
        return Collections.emptyList();
    }

    /**
     * Recursive function to find a DFS path.
     *
     * Flow:
     *   1. Mark current as visited and add it to the path.
     *   2. If current == end, return true (path found).
     *   3. For each unvisited neighbor:
     *      - Recurse into the neighbor.
     *      - If recursion returns true, propagate true upward.
     *   4. If no neighbor leads to end:
     *      - Remove current from path (backtracking).
     *      - Return false.
     *
     * Backtracking: a vertex is removed from the path when it does not lead
     * to the destination, so the path only contains vertices that lead to end.
     *
     * @param graph   The RailwayGraph object
     * @param current Current station code
     * @param end     Destination station code
     * @param visited Set of visited vertices
     * @param path    Current path list (modified recursively)
     * @return true if a path to end is found, false otherwise
     */
    private static boolean dfsPathUtil(RailwayGraph graph, String current, String end,
                                       Set<String> visited, List<String> path) {
        visited.add(current);
        path.add(current);

        // Base case: if destination is reached, stop and return true
        if (current.equals(end)) {
            return true;
        }

        // Recurse into each unvisited neighbor
        for (Route route : graph.getConnections(current)) {
            String neighbor = route.getDestination();
            if (!visited.contains(neighbor)) {
                if (dfsPathUtil(graph, neighbor, end, visited, path)) {
                    return true;
                }
            }
        }

        // Backtracking: remove current from path because it does not lead to end
        path.remove(path.size() - 1);
        return false;
    }
}
