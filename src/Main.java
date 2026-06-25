/**
 * Main.java - Entry point that runs both Task 1 and Task 2 sequentially.
 *
 * However, each task can be run INDEPENDENTLY:
 *
 *   Task 1 only: Run task1/Task1Demo.java
 *     -> Demonstrates graph building: Station, Route, RailwayGraph
 *     -> addStation, addRoute, getConnections, removeStation, removeRoute
 *
 *   Task 2 only: Run task2/Task2Demo.java
 *     -> Demonstrates traversal: BFS, DFS, pathfinding
 *     -> BFS traversal, DFS traversal, shortest path, DFS path
 *     -> Opens Graph Visualization GUI
 *
 *   Both tasks: Run this Main.java
 *     -> Runs Task 1 first, then Task 2, then opens GUI
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("  REMEDIAL MODULE 6 - GRAPH (NIM 2024-484)");
        System.out.println("  Running Task 1 and Task 2 sequentially");
        System.out.println("====================================================\n");

        // Run Task 1
        System.out.println("########## TASK 1 ##########\n");
        task1.Task1Demo.main(args);

        // Separator
        System.out.println("\n\n");
        System.out.println("########## TASK 2 ##########\n");

        // Run Task 2
        task2.Task2Demo.main(args);
    }
}
