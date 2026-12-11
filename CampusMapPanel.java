import javax.swing.*;
import java.awt.*;
import java.util.*;

// Draws a simple campus map and highlights the selected route.
public class CampusMapPanel extends JPanel {
    private final CampusGraph graph;
    private final Map<String, Point> points = new LinkedHashMap<>();
    private java.util.List<String> route = new ArrayList<>();

    public CampusMapPanel(CampusGraph graph) {
        this.graph = graph;
        setPreferredSize(new Dimension(650, 410));
        setBackground(new Color(220, 237, 214));
        points.put("Main Gate", new Point(65, 285));
        points.put("Cafeteria", new Point(165, 115));
        points.put("Admin Office", new Point(300, 215));
        points.put("Computer Science Block", new Point(340, 90));
        points.put("Library", new Point(500, 100));
        points.put("Science Block", new Point(510, 235));
        points.put("Parking", new Point(170, 300));
        points.put("Auditorium", new Point(385, 330));
        points.put("Medical Center", new Point(570, 330));
    }

    public void setRoute(java.util.List<String> newRoute) {
        route = new ArrayList<>(newRoute);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics;
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(new Color(216, 235, 207));
        g.fillRect(0, 0, getWidth(), getHeight());

        // Draw campus walkways.
        g.setColor(new Color(247, 247, 235));
        g.setStroke(new BasicStroke(18, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.drawLine(20, 355, getWidth() - 20, 355);
        g.drawLine(110, 35, 110, getHeight() - 20);
        g.drawLine(315, 35, 315, getHeight() - 20);
        g.drawLine(520, 35, 520, getHeight() - 20);

        // Draw graph edges; blocked roads appear red.
        for (String from : graph.getPlaces()) {
            Point a = points.get(from);
            for (CampusGraph.Edge edge : graph.getEdges(from))
                if (graph.getPlaces().indexOf(from) < graph.getPlaces().indexOf(edge.to)) {
                    Point b = points.get(edge.to);
                    g.setColor(edge.blocked ? new Color(200, 55, 55) : new Color(130, 155, 130));
                    g.setStroke(new BasicStroke(3));
                    g.drawLine(a.x, a.y, b.x, b.y);
                }
        }

        // Selected shortest route is blue.
        g.setColor(new Color(20, 112, 235));
        g.setStroke(new BasicStroke(7, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        for (int i = 0; i < route.size() - 1; i++) {
            Point a = points.get(route.get(i));
            Point b = points.get(route.get(i + 1));
            g.drawLine(a.x, a.y, b.x, b.y);
        }

        // Draw buildings and their names.
        for (String name : graph.getPlaces()) {
            Point p = points.get(name);
            g.setColor(new Color(70, 90, 75, 45));
            g.fillRoundRect(p.x - 47, p.y - 25, 95, 48, 12, 12);
            g.setColor(Color.WHITE);
            g.fillRoundRect(p.x - 50, p.y - 29, 95, 48, 12, 12);
            g.setColor(new Color(55, 85, 125));
            g.setStroke(new BasicStroke(2));
            g.drawRoundRect(p.x - 50, p.y - 29, 95, 48, 12, 12);
            String label = name.equals("Computer Science Block") ? "CS Block" : name;
            g.setFont(new Font("Arial", Font.BOLD, 10));
            FontMetrics fm = g.getFontMetrics();
            g.setColor(new Color(16, 43, 83));
            g.drawString(label, p.x - fm.stringWidth(label) / 2, p.y + 1);
        }
        g.setFont(new Font("Arial", Font.BOLD, 13));
        g.setColor(new Color(16, 43, 83));
        g.drawString("CAMPUS MAP | Blue = route, Red = blocked road", 14, 20);
    }
}
