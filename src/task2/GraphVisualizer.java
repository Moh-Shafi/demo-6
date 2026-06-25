package task2;

import task1.RailwayGraph;
import task1.Route;
import task1.Station;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.util.*;
import java.util.List;

/**
 * GraphVisualizer displays the railway graph visually using Java Swing.
 *
 * This class creates a GUI window with multiple tabs:
 *   1. Full Graph      - Shows all stations and routes with weights
 *   2. BFS Traversal   - Highlights BFS visit order level by level
 *   3. DFS Traversal   - Highlights DFS visit order with backtracking
 *   4. Shortest Path   - Shows BFS shortest path (JEM -> YOG)
 *   5. After Removal   - Shows graph after removing route MAD-KLT and station JEM
 *
 * No external libraries required - uses only Java Swing (built into JDK).
 */
public class GraphVisualizer {

    // Station positions on the canvas (x, y)
    private static final Map<String, int[]> POS = new HashMap<>();
    static {
        POS.put("SBY", new int[]{100, 350});
        POS.put("MLG", new int[]{320, 180});
        POS.put("MAD", new int[]{380, 400});
        POS.put("JEM", new int[]{600, 70});
        POS.put("KLT", new int[]{600, 350});
        POS.put("YOG", new int[]{720, 180});
    }

    private static final int VERTEX_RADIUS = 35;
    private static final Color VERTEX_COLOR = new Color(233, 69, 96);
    private static final Color HUB_COLOR = new Color(15, 52, 96);
    private static final Color EDGE_COLOR = new Color(78, 204, 163);
    private static final Color HIGHLIGHT_COLOR = new Color(255, 193, 7);
    private static final Color BG_COLOR = new Color(22, 33, 62);
    private static final Color TEXT_COLOR = new Color(238, 238, 238);

    /**
     * Opens the graph visualization window with all tabs.
     */
    public static void show(RailwayGraph graph, List<String> bfsOrder,
                            List<String> dfsOrder, List<String> shortestPath,
                            List<String> dfsPath, RailwayGraph removedGraph) {
        JFrame frame = new JFrame("Railway Graph Visualization - Module 6 (NIM 2024-484)");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 600);
        frame.setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setBackground(new Color(15, 20, 40));
        tabs.setForeground(TEXT_COLOR);

        tabs.addTab("Full Graph", new GraphPanel(graph, null, null, "Full Railway Network (Undirected, Weighted)"));
        tabs.addTab("BFS Traversal", new GraphPanel(graph, bfsOrder, null, "BFS from SBY (Level by Level)"));
        tabs.addTab("DFS Traversal", new GraphPanel(graph, dfsOrder, null, "DFS from SBY (Deep First)"));
        tabs.addTab("Shortest Path (BFS)", new GraphPanel(graph, null, shortestPath, "BFS Shortest Path: JEM -> YOG (3 stops)"));
        tabs.addTab("DFS Path", new GraphPanel(graph, null, dfsPath, "DFS Path: JEM -> YOG (5 stops)"));
        tabs.addTab("After Removal", new GraphPanel(removedGraph, null, null, "After removing route MAD-KLT and station JEM"));

        frame.add(tabs);
        frame.setVisible(true);
    }

    static class GraphPanel extends JPanel {
        private final RailwayGraph graph;
        private final List<String> highlightOrder;
        private final List<String> highlightPath;
        private final String title;

        GraphPanel(RailwayGraph graph, List<String> highlightOrder,
                   List<String> highlightPath, String title) {
            this.graph = graph;
            this.highlightOrder = highlightOrder;
            this.highlightPath = highlightPath;
            this.title = title;
            setBackground(BG_COLOR);
            setPreferredSize(new Dimension(850, 520));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2d.setColor(TEXT_COLOR);
            g2d.setFont(new Font("Segoe UI", Font.BOLD, 16));
            g2d.drawString(title, 20, 25);

            Set<String> highlighted = new HashSet<>();
            if (highlightOrder != null) highlighted.addAll(highlightOrder);
            if (highlightPath != null) highlighted.addAll(highlightPath);

            Set<String> highlightEdges = new HashSet<>();
            if (highlightPath != null) {
                for (int i = 0; i < highlightPath.size() - 1; i++) {
                    highlightEdges.add(edgeKey(highlightPath.get(i), highlightPath.get(i + 1)));
                }
            }
            if (highlightOrder != null) {
                for (int i = 0; i < highlightOrder.size() - 1; i++) {
                    String a = highlightOrder.get(i);
                    String b = highlightOrder.get(i + 1);
                    if (graph.getConnections(a).stream().anyMatch(r -> r.getDestination().equals(b))) {
                        highlightEdges.add(edgeKey(a, b));
                    }
                }
            }

            for (String code : graph.getAdjacencyList().keySet()) {
                int[] pos1 = POS.get(code);
                if (pos1 == null) continue;
                for (Route route : graph.getConnections(code)) {
                    String dest = route.getDestination();
                    int[] pos2 = POS.get(dest);
                    if (pos2 == null) continue;
                    if (code.compareTo(dest) > 0) continue;

                    String eKey = edgeKey(code, dest);
                    boolean isHighlighted = highlightEdges.contains(eKey);

                    if (isHighlighted) {
                        g2d.setColor(HIGHLIGHT_COLOR);
                        g2d.setStroke(new BasicStroke(4));
                    } else {
                        g2d.setColor(EDGE_COLOR);
                        g2d.setStroke(new BasicStroke(2));
                    }
                    g2d.drawLine(pos1[0], pos1[1], pos2[0], pos2[1]);

                    int midX = (pos1[0] + pos2[0]) / 2;
                    int midY = (pos1[1] + pos2[1]) / 2;
                    g2d.setColor(new Color(200, 200, 200));
                    g2d.setFont(new Font("Segoe UI", Font.PLAIN, 10));
                    String weight = route.getDistance() + "km/" + route.getTravelTime() + "m/Rp" + (int) route.getFare() / 1000 + "k";
                    g2d.drawString(weight, midX - 35, midY - 5);
                }
            }

            for (String code : graph.getAllStations().keySet()) {
                int[] pos = POS.get(code);
                if (pos == null) continue;
                Station station = graph.getStation(code);
                boolean isHighlighted = highlighted.contains(code);

                Color fill;
                if (isHighlighted) fill = HIGHLIGHT_COLOR;
                else if (code.equals("MAD")) fill = HUB_COLOR;
                else fill = VERTEX_COLOR;

                Ellipse2D circle = new Ellipse2D.Double(
                    pos[0] - VERTEX_RADIUS, pos[1] - VERTEX_RADIUS,
                    VERTEX_RADIUS * 2, VERTEX_RADIUS * 2);
                g2d.setColor(fill);
                g2d.fill(circle);
                g2d.setColor(Color.WHITE);
                g2d.setStroke(new BasicStroke(2));
                g2d.draw(circle);

                g2d.setColor(isHighlighted ? Color.BLACK : Color.WHITE);
                g2d.setFont(new Font("Segoe UI", Font.BOLD, 13));
                FontMetrics fm = g2d.getFontMetrics();
                g2d.drawString(code, pos[0] - fm.stringWidth(code) / 2, pos[1] + 4);

                g2d.setColor(new Color(180, 180, 180));
                g2d.setFont(new Font("Segoe UI", Font.PLAIN, 10));
                String city = station.getCity();
                g2d.drawString(city, pos[0] - fm.stringWidth(city) / 2, pos[1] + VERTEX_RADIUS + 15);

                if (highlightOrder != null) {
                    int order = highlightOrder.indexOf(code);
                    if (order >= 0) {
                        g2d.setColor(new Color(255, 193, 7));
                        g2d.setFont(new Font("Segoe UI", Font.BOLD, 14));
                        g2d.drawString(String.valueOf(order + 1), pos[0] + VERTEX_RADIUS - 5, pos[1] - VERTEX_RADIUS + 5);
                    }
                }
            }

            drawLegend(g2d);

            if (highlightOrder != null && !highlightOrder.isEmpty()) {
                g2d.setColor(HIGHLIGHT_COLOR);
                g2d.setFont(new Font("Segoe UI", Font.BOLD, 13));
                g2d.drawString("Visit Order: " + String.join(" -> ", highlightOrder), 20, getHeight() - 20);
            }
            if (highlightPath != null && !highlightPath.isEmpty()) {
                g2d.setColor(HIGHLIGHT_COLOR);
                g2d.setFont(new Font("Segoe UI", Font.BOLD, 13));
                g2d.drawString("Path: " + String.join(" -> ", highlightPath)
                    + " (" + (highlightPath.size() - 1) + " stops)", 20, getHeight() - 20);
            }
        }

        private void drawLegend(Graphics2D g2d) {
            int y = getHeight() - 55;
            int x = 20;
            g2d.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            g2d.setColor(VERTEX_COLOR);
            g2d.fillOval(x, y, 14, 14);
            g2d.setColor(TEXT_COLOR);
            g2d.drawString("Station (Vertex)", x + 20, y + 12);
            x += 150;
            g2d.setColor(HUB_COLOR);
            g2d.fillOval(x, y, 14, 14);
            g2d.setColor(TEXT_COLOR);
            g2d.drawString("Hub (MAD, degree=4)", x + 20, y + 12);
            x += 180;
            g2d.setColor(EDGE_COLOR);
            g2d.setStroke(new BasicStroke(2));
            g2d.drawLine(x, y + 7, x + 30, y + 7);
            g2d.setColor(TEXT_COLOR);
            g2d.drawString("Route (Edge)", x + 38, y + 12);
            x += 120;
            g2d.setColor(HIGHLIGHT_COLOR);
            g2d.setStroke(new BasicStroke(4));
            g2d.drawLine(x, y + 7, x + 30, y + 7);
            g2d.setColor(TEXT_COLOR);
            g2d.drawString("Highlighted", x + 38, y + 12);
        }

        private String edgeKey(String a, String b) {
            return a.compareTo(b) < 0 ? a + "-" + b : b + "-" + a;
        }
    }
}
