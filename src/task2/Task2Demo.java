package task2;

import task1.RailwayGraph;
import task1.Route;

import java.util.*;

/**
 * Task 2 Demo: Graph Traversal & Pathfinding (BFS & DFS)
 *
 * This class is the standalone entry point for Task 2 only.
 * It builds the graph (using Task 1 classes) and then runs BFS/DFS traversal
 * and pathfinding, followed by the GUI visualization.
 *
 * Run in IntelliJ: Right-click Task2Demo.java -> Run
 * Or via command line:
 *   javac -d out src/task1/*.java src/task2/*.java
 *   java -cp out task2.Task2Demo
 */
public class Task2Demo {

    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("  TASK 2: GRAPH TRAVERSAL & PATHFINDING");
        System.out.println("  NIM 2024-484 | Module 6 - Graph");
        System.out.println("====================================================\n");

        // Build the graph (Task 1 classes are reused)
        System.out.println("Building railway graph...");
        RailwayGraph railway = new RailwayGraph();
        railway.addStation("SBY", "Surabaya Gubeng", "Surabaya");
        railway.addStation("MLG", "Malang Kotabaru", "Malang");
        railway.addStation("MAD", "Madiun", "Madiun");
        railway.addStation("JEM", "Jember", "Jember");
        railway.addStation("KLT", "Klaten", "Klaten");
        railway.addStation("YOG", "Yogyakarta", "Yogyakarta");
        railway.addRoute("SBY", "MLG", 95, 120, 120000);
        railway.addRoute("SBY", "MAD", 170, 180, 210000);
        railway.addRoute("MLG", "MAD", 135, 150, 170000);
        railway.addRoute("MLG", "JEM", 75, 90, 95000);
        railway.addRoute("MAD", "KLT", 100, 110, 135000);
        railway.addRoute("KLT", "YOG", 30, 35, 45000);
        railway.addRoute("MAD", "YOG", 120, 130, 155000);
        System.out.println("Graph ready: 6 stations, 7 routes.\n");

        // --- STEP 1: BFS Traversal ---
        System.out.println("[STEP 1] BFS Traversal from SBY");
        BFS.bfsTraversal(railway, "SBY");

        // --- STEP 2: DFS Traversal ---
        System.out.println("\n[STEP 2] DFS Traversal from SBY");
        DFS.dfsTraversal(railway, "SBY");

        // --- STEP 3: Shortest path by stops (BFS) ---
        System.out.println("\n[STEP 3] Shortest Path by Stops (BFS)");
        String start = "JEM";
        String end = "YOG";
        List<String> shortestPath = BFS.findPathBFS(railway, start, end);
        System.out.println("Shortest path from " + start + " to " + end + " (fewest stops): " + shortestPath);
        System.out.println("Number of stops: " + (shortestPath.size() - 1));

        // --- STEP 4: DFS path finding ---
        System.out.println("\n[STEP 4] DFS Path Finding");
        List<String> dfsPath = DFS.findPathDFS(railway, "JEM", "YOG");
        System.out.println("DFS path from JEM to YOG: " + dfsPath);
        System.out.println("Number of stops: " + (dfsPath.size() - 1));

        // --- Comparison ---
        System.out.println("\n[COMPARISON] BFS vs DFS (JEM -> YOG)");
        System.out.println("  BFS: " + shortestPath + " -> " + (shortestPath.size() - 1) + " stops");
        System.out.println("  DFS: " + dfsPath + " -> " + (dfsPath.size() - 1) + " stops");

        // --- STEP 5: Remove route and station, then re-run traversal ---
        System.out.println("\n[STEP 5] Remove Route MAD-KLT & Station JEM, Re-run Traversal");
        railway.removeRoute("MAD", "KLT");
        railway.removeStation("JEM");
        BFS.bfsTraversal(railway, "SBY");
        DFS.dfsTraversal(railway, "SBY");

        System.out.println("\n====================================================");
        System.out.println("  TASK 2 DEMO COMPLETE");
        System.out.println("  Opening Graph Visualization GUI...");
        System.out.println("====================================================");

        // Build full graph again for visualization
        RailwayGraph fullGraph = new RailwayGraph();
        fullGraph.addStation("SBY", "Surabaya Gubeng", "Surabaya");
        fullGraph.addStation("MLG", "Malang Kotabaru", "Malang");
        fullGraph.addStation("MAD", "Madiun", "Madiun");
        fullGraph.addStation("JEM", "Jember", "Jember");
        fullGraph.addStation("KLT", "Klaten", "Klaten");
        fullGraph.addStation("YOG", "Yogyakarta", "Yogyakarta");
        fullGraph.addRoute("SBY", "MLG", 95, 120, 120000);
        fullGraph.addRoute("SBY", "MAD", 170, 180, 210000);
        fullGraph.addRoute("MLG", "MAD", 135, 150, 170000);
        fullGraph.addRoute("MLG", "JEM", 75, 90, 95000);
        fullGraph.addRoute("MAD", "KLT", 100, 110, 135000);
        fullGraph.addRoute("KLT", "YOG", 30, 35, 45000);
        fullGraph.addRoute("MAD", "YOG", 120, 130, 155000);

        // Compute traversal orders for visualization
        List<String> bfsOrder = getBFSOrder(fullGraph, "SBY");
        List<String> dfsOrder = getDFSOrder(fullGraph, "SBY");
        List<String> bfsShortest = BFS.findPathBFS(fullGraph, "JEM", "YOG");
        List<String> dfsPathFound = DFS.findPathDFS(fullGraph, "JEM", "YOG");

        // The removedGraph is the graph after removal (already modified above as "railway")
        GraphVisualizer.show(fullGraph, bfsOrder, dfsOrder, bfsShortest, dfsPathFound, railway);
    }

    /**
     * Helper method to get BFS traversal order as a List for visualization.
     */
    private static List<String> getBFSOrder(RailwayGraph graph, String startCode) {
        List<String> order = new ArrayList<>();
        if (!graph.getAllStations().containsKey(startCode)) return order;
        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();
        queue.add(startCode);
        visited.add(startCode);
        while (!queue.isEmpty()) {
            String current = queue.poll();
            order.add(current);
            for (Route route : graph.getConnections(current)) {
                String neighbor = route.getDestination();
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        return order;
    }

    /**
     * Helper method to get DFS traversal order as a List for visualization.
     */
    private static List<String> getDFSOrder(RailwayGraph graph, String startCode) {
        List<String> order = new ArrayList<>();
        if (!graph.getAllStations().containsKey(startCode)) return order;
        Set<String> visited = new HashSet<>();
        dfsOrderHelper(graph, startCode, visited, order);
        return order;
    }

    private static void dfsOrderHelper(RailwayGraph graph, String current,
                                       Set<String> visited, List<String> order) {
        visited.add(current);
        order.add(current);
        for (Route route : graph.getConnections(current)) {
            String neighbor = route.getDestination();
            if (!visited.contains(neighbor)) {
                dfsOrderHelper(graph, neighbor, visited, order);
            }
        }
    }
}
