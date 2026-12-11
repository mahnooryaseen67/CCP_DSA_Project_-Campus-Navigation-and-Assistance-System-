import java.util.*;

// Stores campus locations, roads, and the required DSA algorithms.
public class CampusGraph {
    private final Map<String, List<Edge>> graph = new LinkedHashMap<>();

    public static class Edge {
        public String to;
        public int distance;
        public boolean blocked;
        Edge(String to, int distance) { this.to = to; this.distance = distance; }
    }

    public static class Route {
        public ArrayList<String> path;
        public int distance;
        Route(ArrayList<String> path, int distance) {
            this.path = path; this.distance = distance;
        }
    }

    public CampusGraph() {
        String[] places = {"Main Gate", "Cafeteria", "Admin Office", "Computer Science Block",
            "Library", "Science Block", "Parking", "Auditorium", "Medical Center"};
        for (String place : places) graph.put(place, new ArrayList<>());
        addRoad("Main Gate", "Cafeteria", 3);
        addRoad("Main Gate", "Parking", 2);
        addRoad("Main Gate", "Admin Office", 4);
        addRoad("Cafeteria", "Computer Science Block", 3);
        addRoad("Cafeteria", "Admin Office", 2);
        addRoad("Parking", "Admin Office", 3);
        addRoad("Parking", "Auditorium", 4);
        addRoad("Admin Office", "Computer Science Block", 2);
        addRoad("Admin Office", "Science Block", 4);
        addRoad("Computer Science Block", "Library", 3);
        addRoad("Library", "Science Block", 2);
        addRoad("Science Block", "Auditorium", 3);
        addRoad("Auditorium", "Medical Center", 2);
        addRoad("Science Block", "Medical Center", 4);
    }

    private void addRoad(String a, String b, int distance) {
        graph.get(a).add(new Edge(b, distance));
        graph.get(b).add(new Edge(a, distance));
    }

    public ArrayList<String> getPlaces() { return new ArrayList<>(graph.keySet()); }
    public List<Edge> getEdges(String place) { return graph.get(place); }

    // Linear Search: checks every location until it finds a match.
    public String linearSearch(String word) {
        for (String place : graph.keySet())
            if (place.equalsIgnoreCase(word.trim())) return place;
        return null;
    }

    // Bubble Sort: arranges campus locations alphabetically.
    public ArrayList<String> bubbleSort() {
        ArrayList<String> list = getPlaces();
        for (int i = 0; i < list.size() - 1; i++)
            for (int j = 0; j < list.size() - i - 1; j++)
                if (list.get(j).compareToIgnoreCase(list.get(j + 1)) > 0) {
                    String temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
        return list;
    }

    // BFS: visits connected locations level by level using a Queue.
    public ArrayList<String> bfs(String start) {
        ArrayList<String> visited = new ArrayList<>();
        Queue<String> queue = new LinkedList<>();
        HashSet<String> seen = new HashSet<>();
        queue.add(start);
        seen.add(start);
        while (!queue.isEmpty()) {
            String current = queue.remove();
            visited.add(current);
            for (Edge edge : graph.get(current))
                if (!edge.blocked && !seen.contains(edge.to)) {
                    seen.add(edge.to);
                    queue.add(edge.to);
                }
        }
        return visited;
    }

    // Dijkstra: finds the path with the smallest total road distance.
    public Route dijkstra(String start, String end) {
        HashMap<String, Integer> dist = new HashMap<>();
        HashMap<String, String> previous = new HashMap<>();
        HashSet<String> visited = new HashSet<>();
        for (String place : graph.keySet()) dist.put(place, Integer.MAX_VALUE);
        dist.put(start, 0);

        while (visited.size() < graph.size()) {
            String current = null;
            int smallest = Integer.MAX_VALUE;
            for (String place : graph.keySet())
                if (!visited.contains(place) && dist.get(place) < smallest) {
                    smallest = dist.get(place);
                    current = place;
                }
            if (current == null) break;
            if (current.equals(end)) break;
            visited.add(current);
            for (Edge edge : graph.get(current)) {
                if (edge.blocked || visited.contains(edge.to)) continue;
                int newDistance = dist.get(current) + edge.distance;
                if (newDistance < dist.get(edge.to)) {
                    dist.put(edge.to, newDistance);
                    previous.put(edge.to, current);
                }
            }
        }
        if (dist.get(end) == Integer.MAX_VALUE) return new Route(new ArrayList<>(), 0);
        ArrayList<String> path = new ArrayList<>();
        String step = end;
        while (step != null) {
            path.add(0, step);
            step = previous.get(step);
        }
        if (!path.get(0).equals(start)) return new Route(new ArrayList<>(), 0);
        return new Route(path, dist.get(end));
    }

    // Road blocking and restoration.
    public boolean blockRoad(String a, String b) {
        boolean found = false;
        for (Edge edge : graph.get(a)) if (edge.to.equals(b)) {
            edge.blocked = true; found = true;
        }
        for (Edge edge : graph.get(b)) if (edge.to.equals(a)) edge.blocked = true;
        return found;
    }

    public void restoreRoads() {
        for (List<Edge> edges : graph.values())
            for (Edge edge : edges) edge.blocked = false;
    }
}
