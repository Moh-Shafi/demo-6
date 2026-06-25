# Railway Graph - Module 6 (Graph Data Structure)

**NIM 2024-484 | Remedial Module 6 - GRAPH**

## Project Overview

This project implements a Railway Graph using an **Undirected Weighted Graph** with an **Adjacency List** data structure. It includes BFS and DFS traversal algorithms for pathfinding.

## Project Structure

```
Demo6/
├── src/
│   ├── task1/                        # Task 1: Building the Railway Graph
│   │   ├── Station.java              # Vertex class (code, name, city)
│   │   ├── Route.java                # Weighted Edge class (distance, travelTime, fare)
│   │   ├── RailwayGraph.java         # Graph with Adjacency List (HashMap)
│   │   └── Task1Demo.java            # Standalone demo for Task 1
│   │
│   ├── task2/                        # Task 2: Graph Traversal & Pathfinding
│   │   ├── BFS.java                  # Breadth-First Search (Queue/FIFO)
│   │   ├── DFS.java                  # Depth-First Search (Recursion)
│   │   ├── GraphVisualizer.java      # GUI visualization (Java Swing)
│   │   └── Task2Demo.java            # Standalone demo for Task 2 (+ GUI)
│   │
│   └── Main.java                     # Runs both Task 1 and Task 2 sequentially
│
├── VIDEO_SCRIPT.txt                  # Complete video script for remedial
├── .gitignore
└── README.md                         # This file
```

## Requirements

- **Java JDK 25** (or any JDK >= 17)
- **IntelliJ IDEA** (recommended) or any Java IDE

## How to Run

### Option 1: IntelliJ IDEA (Recommended)

1. Open the `Demo6` folder in IntelliJ IDEA
2. Wait for the project to index
3. Run individual tasks:
   - **Task 1 only**: Right-click `src/task1/Task1Demo.java` → **Run**
   - **Task 2 only**: Right-click `src/task2/Task2Demo.java` → **Run** (opens GUI)
   - **Both tasks**: Right-click `src/Main.java` → **Run**

### Option 2: Command Line (PowerShell)

```powershell
# Compile all Java files
javac -d out src/task1/*.java src/task2/*.java src/Main.java

# Run Task 1 only
java -cp out task1.Task1Demo

# Run Task 2 only (opens GUI window)
java -cp out task2.Task2Demo

# Run both tasks
java -cp out Main
```

## Task 1: Building the Railway Graph

### Classes

#### Station (Vertex)
- `code` (String): Unique station identifier (e.g. "SBY")
- `name` (String): Full station name (e.g. "Surabaya Gubeng")
- `city` (String): City where station is located

#### Route (Weighted Edge)
- `destination` (String): Connected station code
- `distance` (int): Weight 1 - Physical distance (km)
- `travelTime` (int): Weight 2 - Travel time (minutes)
- `fare` (double): Weight 3 - Ticket fare (Rp)

#### RailwayGraph (Adjacency List)
- `HashMap<String, Station>`: Stores vertex details by code
- `HashMap<String, ArrayList<Route>>`: Adjacency list for edges

### Operations
- `addStation(code, name, city)`: Add a vertex
- `addRoute(source, dest, distance, time, fare)`: Add undirected weighted edge (both directions)
- `getConnections(code)`: Get all routes from a station
- `removeStation(code)`: Remove vertex + all associated edges
- `removeRoute(source, dest)`: Remove edge from both directions
- `printGraph()`: Print adjacency list

## Task 2: Graph Traversal & Pathfinding

### BFS (Breadth-First Search)
- Uses **Queue (FIFO)** data structure
- Explores level by level
- `bfsTraversal(startCode)`: Print all reachable stations in BFS order
- `findPathBFS(start, end)`: Find shortest path by number of stops

### DFS (Depth-First Search)
- Uses **Recursion** (system call stack / LIFO)
- Explores as deep as possible before backtracking
- `dfsTraversal(startCode)`: Print stations in DFS order
- `findPathDFS(start, end)`: Find a path (not guaranteed shortest)

### Graph Visualizer (GUI)
- Java Swing application with 6 tabs:
  - Full Graph, BFS Traversal, DFS Traversal
  - Shortest Path (BFS), DFS Path, After Removal

## Sample Data

| Station Code | Name              | City        |
|--------------|-------------------|-------------|
| SBY          | Surabaya Gubeng   | Surabaya    |
| MLG          | Malang Kotabaru   | Malang      |
| MAD          | Madiun            | Madiun      |
| JEM          | Jember            | Jember      |
| KLT          | Klaten            | Klaten      |
| YOG          | Yogyakarta        | Yogyakarta  |

| Route       | Distance (km) | Time (min) | Fare (Rp) |
|-------------|---------------|------------|-----------|
| SBY - MLG   | 95            | 120        | 120,000   |
| SBY - MAD   | 170           | 180        | 210,000   |
| MLG - MAD   | 135           | 150        | 170,000   |
| MLG - JEM   | 75            | 90         | 95,000    |
| MAD - KLT   | 100           | 110        | 135,000   |
| KLT - YOG   | 30            | 35         | 45,000    |
| MAD - YOG   | 120           | 130        | 155,000   |

## Key Concepts

- **Graph G = (V, E)**: V = stations (vertices), E = routes (edges)
- **Undirected Graph**: Edges are bidirectional (A→B and B→A)
- **Weighted Graph**: Each edge has 3 weights (distance, time, fare)
- **Adjacency List**: Memory efficient for sparse graphs - O(V + E) space
- **BFS**: Shortest path by stops on unweighted graphs - O(V + E) time
- **DFS**: Deep exploration with backtracking - O(V + E) time

## Technologies

- Java (JDK 25)
- Java Swing (GUI - built into JDK)
- No external libraries required

## Author

**NIM 2024-484**
Remedial Module 6 - Graph Data Structure
