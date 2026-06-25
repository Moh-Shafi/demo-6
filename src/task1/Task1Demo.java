package task1;

public class Task1Demo {

    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("  TASK 1: BUILDING THE RAILWAY GRAPH");
        System.out.println("  NIM 2024-484 | Module 6 - Graph");
        System.out.println("====================================================\n");

        RailwayGraph railway = new RailwayGraph();

        // --- STEP 1: Add vertices (stations) ---
        System.out.println("[STEP 1] Add Stations (Vertices)");
        railway.addStation("SBY", "Surabaya Gubeng", "Surabaya");
        railway.addStation("MLG", "Malang Kotabaru", "Malang");
        railway.addStation("MAD", "Madiun", "Madiun");
        railway.addStation("JEM", "Jember", "Jember");
        railway.addStation("KLT", "Klaten", "Klaten");
        railway.addStation("YOG", "Yogyakarta", "Yogyakarta");
        System.out.println("Added: SBY, MLG, MAD, JEM, KLT, YOG\n");

        // --- STEP 2: Add weighted edges (routes) ---
        System.out.println("[STEP 2] Add Routes (Weighted Edges)");
        railway.addRoute("SBY", "MLG", 95, 120, 120000);
        railway.addRoute("SBY", "MAD", 170, 180, 210000);
        railway.addRoute("MLG", "MAD", 135, 150, 170000);
        railway.addRoute("MLG", "JEM", 75, 90, 95000);
        railway.addRoute("MAD", "KLT", 100, 110, 135000);
        railway.addRoute("KLT", "YOG", 30, 35, 45000);
        railway.addRoute("MAD", "YOG", 120, 130, 155000);
        System.out.println("Added 7 routes.\n");

        // Print the entire adjacency list
        railway.printGraph();

        // --- STEP 3: Get connections from a specific station ---
        System.out.println("\n[STEP 3] Get Connections from MAD");
        for (Route route : railway.getConnections("MAD")) {
            System.out.println("   " + route);
        }
        System.out.println("Degree of MAD: " + railway.getConnections("MAD").size());

        // --- STEP 4: Remove a route ---
        System.out.println("\n[STEP 4] Remove Route MAD-KLT");
        railway.removeRoute("MAD", "KLT");
        railway.printGraph();

        // --- STEP 5: Remove a station ---
        System.out.println("\n[STEP 5] Remove Station JEM");
        railway.removeStation("JEM");
        railway.printGraph();

        System.out.println("\n====================================================");
        System.out.println("  TASK 1 DEMO COMPLETE");
        System.out.println("====================================================");
    }
}
