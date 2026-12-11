import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.*;

// Main window and user interface of the Campus Navigation project.
public class CampusNavigationApp extends JFrame {
    private final Color NAVY = new Color(16, 43, 83);
    private final Color BLUE = new Color(22, 117, 232);
    private final Color PALE = new Color(235, 243, 255);
    private final Color GREEN = new Color(32, 155, 95);
    private final Color RED = new Color(200, 55, 55);

    private final CampusGraph campus = new CampusGraph();
    private final ArrayList<String> history = new ArrayList<>();
    private final Queue<String> helpQueue = new LinkedList<>();
    private JComboBox<String> startBox, endBox;
    private JTextField searchField, helpField;
    private JTextArea output;
    private JLabel distanceLabel, timeLabel, queueLabel;
    private CampusMapPanel map;
    private java.util.List<String> currentRoute = new ArrayList<>();

    public CampusNavigationApp() {
        setTitle("Campus Navigation and Assistance System");
        setSize(1280, 820);
        setMinimumSize(new Dimension(1050, 700));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        add(sidebar(), BorderLayout.WEST);
        add(mainPanel(), BorderLayout.CENTER);
        showMessage("Welcome to Campus Navigation and Assistance System!\n\n"
                + "Choose a starting location and destination, then click Find Route.\n"
                + "Use the buttons to test all Data Structures features.");
    }

    // Left navigation menu.
    private JPanel sidebar() {
        JPanel p = new JPanel();
        p.setPreferredSize(new Dimension(205, 0));
        p.setBackground(NAVY);
        p.setBorder(new EmptyBorder(25, 14, 20, 14));
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        JLabel logo = new JLabel("HITMS");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 29));
        JLabel sub = new JLabel("Campus Assistant");
        sub.setForeground(new Color(195, 215, 245));
        sub.setBorder(new EmptyBorder(5, 0, 25, 0));
        p.add(logo); p.add(sub);
        p.add(navButton("Dashboard", () -> showMessage("Welcome to Campus Navigation System.")));
        p.add(navButton("Find Location", this::searchLocation));
        p.add(navButton("Shortest Route", this::findRoute));
        p.add(navButton("Emergency", this::emergency));
        p.add(navButton("Help Desk", this::addRequest));
        p.add(navButton("History", this::showHistory));
        p.add(Box.createVerticalGlue());
        JLabel footer = new JLabel("<html>Navigate • Explore<br>Get Help</html>");
        footer.setForeground(new Color(195, 215, 245));
        p.add(footer);
        return p;
    }

    private JButton navButton(String text, Runnable action) {
        JButton b = new JButton(text);
        b.setMaximumSize(new Dimension(180, 43));
        b.setAlignmentX(Component.LEFT_ALIGNMENT);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setForeground(Color.WHITE);
        b.setBackground(new Color(26, 66, 118));
        b.setFont(new Font("Arial", Font.BOLD, 14));
        b.setFocusPainted(false);
        b.setBorder(new EmptyBorder(10, 13, 10, 5));
        b.addActionListener(e -> action.run());
        return b;
    }

    // Main dashboard layout.
    private JPanel mainPanel() {
        JPanel main = new JPanel(new BorderLayout(12, 12));
        main.setBackground(PALE);
        main.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel header = new JPanel();
        header.setBackground(NAVY);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBorder(new EmptyBorder(16, 20, 16, 20));
        JLabel title = new JLabel("Campus Navigation");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        JLabel tagline = new JLabel("Find your destination. Discover the shortest route. Get assistance.");
        tagline.setForeground(new Color(215, 230, 250));
        header.add(title); header.add(Box.createVerticalStrut(5)); header.add(tagline);

        JPanel top = new JPanel(new BorderLayout(0, 10));
        top.setOpaque(false);
        top.add(header, BorderLayout.NORTH);
        top.add(searchPanel(), BorderLayout.CENTER);

        map = new CampusMapPanel(campus);
        JPanel middle = new JPanel(new BorderLayout(12, 0));
        middle.setOpaque(false);
        middle.add(map, BorderLayout.CENTER);
        middle.add(rightPanel(), BorderLayout.EAST);

        JPanel all = new JPanel(new BorderLayout(0, 12));
        all.setOpaque(false);
        all.add(top, BorderLayout.NORTH);
        all.add(middle, BorderLayout.CENTER);
        all.add(bottomPanel(), BorderLayout.SOUTH);
        main.add(all, BorderLayout.CENTER);
        return main;
    }

    // Search box and start/destination selectors.
    private JPanel searchPanel() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Color.WHITE);
        p.setBorder(new EmptyBorder(10, 10, 10, 10));
        searchField = new JTextField(12);
        startBox = new JComboBox<>(campus.getPlaces().toArray(new String[0]));
        endBox = new JComboBox<>(campus.getPlaces().toArray(new String[0]));
        startBox.setSelectedItem("Main Gate");
        endBox.setSelectedItem("Library");
        searchField.addActionListener(e -> searchLocation());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 5, 4, 5); c.fill = GridBagConstraints.HORIZONTAL;
        c.gridx = 0; c.gridy = 0; p.add(new JLabel("Search"), c);
        c.gridx = 1; p.add(searchField, c);
        c.gridx = 2; p.add(new JLabel("Start"), c);
        c.gridx = 3; p.add(startBox, c);
        c.gridx = 4; p.add(new JLabel("Destination"), c);
        c.gridx = 5; p.add(endBox, c);
        c.gridx = 6;
        JButton find = button("Find Route", BLUE);
        find.addActionListener(e -> findRoute());
        p.add(find, c);
        return p;
    }

    // Right-side cards for route, emergency, and road controls.
    private JPanel rightPanel() {
        JPanel right = new JPanel();
        right.setPreferredSize(new Dimension(235, 0));
        right.setOpaque(false);
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));

        JPanel route = card("ROUTE DETAILS");
        distanceLabel = new JLabel("Distance: --");
        timeLabel = new JLabel("Estimated time: --");
        route.add(distanceLabel); route.add(Box.createVerticalStrut(8)); route.add(timeLabel);
        route.add(Box.createVerticalStrut(10));
        route.add(actionButton("Show BFS Traversal", NAVY, this::showBFS));
        route.add(Box.createVerticalStrut(6));
        route.add(actionButton("Sort Locations (A-Z)", BLUE, this::showSorted));

        JPanel emergency = card("EMERGENCY");
        emergency.add(new JLabel("<html>Nearest medical facility<br><b>Medical Center</b></html>"));
        emergency.add(Box.createVerticalStrut(8));
        emergency.add(actionButton("Navigate to Medical", RED, this::emergency));

        JPanel roads = card("ROAD CONTROL");
        roads.add(new JLabel("<html>Block the road between<br>selected locations.</html>"));
        roads.add(Box.createVerticalStrut(7));
        roads.add(actionButton("Block Selected Road", RED, this::blockRoad));
        roads.add(Box.createVerticalStrut(5));
        roads.add(actionButton("Restore All Roads", GREEN, this::restoreRoads));

        right.add(route); right.add(Box.createVerticalStrut(10));
        right.add(emergency); right.add(Box.createVerticalStrut(10)); right.add(roads);
        return right;
    }

    private JPanel card(String title) {
        JPanel p = new JPanel();
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(205, 219, 239)),
                new EmptyBorder(12, 12, 12, 12)));
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel heading = new JLabel(title);
        heading.setForeground(NAVY);
        heading.setFont(new Font("Arial", Font.BOLD, 14));
        heading.setBorder(new EmptyBorder(0, 0, 10, 0));
        p.add(heading);
        return p;
    }

    // Bottom section: help desk queue and output.
    private JPanel bottomPanel() {
        JPanel p = new JPanel(new GridLayout(1, 2, 12, 0));
        p.setOpaque(false);
        JPanel help = card("HELP DESK QUEUE (FIFO)");
        helpField = new JTextField();
        queueLabel = new JLabel("Requests waiting: 0");
        help.add(helpField); help.add(Box.createVerticalStrut(6)); help.add(queueLabel);
        help.add(Box.createVerticalStrut(6));
        help.add(actionButton("Add Request", BLUE, this::addRequest));
        help.add(Box.createVerticalStrut(5));
        help.add(actionButton("Serve Next", GREEN, this::serveRequest));

        JPanel result = card("SYSTEM OUTPUT");
        output = new JTextArea(5, 25);
        output.setEditable(false);
        output.setLineWrap(true);
        output.setWrapStyleWord(true);
        output.setFont(new Font("Arial", Font.PLAIN, 12));
        output.setBackground(new Color(248, 250, 255));
        result.add(new JScrollPane(output));
        p.add(help); p.add(result);
        return p;
    }

    private JButton button(String text, Color color) {
        JButton b = new JButton(text);
        b.setForeground(Color.WHITE); b.setBackground(color);
        b.setFont(new Font("Arial", Font.BOLD, 12));
        b.setFocusPainted(false); b.setBorder(new EmptyBorder(8, 10, 8, 10));
        return b;
    }

    private JButton actionButton(String text, Color color, Runnable action) {
        JButton b = button(text, color);
        b.setAlignmentX(Component.LEFT_ALIGNMENT);
        b.addActionListener(e -> action.run());
        return b;
    }

    // Linear Search feature.
    private void searchLocation() {
        String place = campus.linearSearch(searchField.getText());
        if (place == null) showMessage("Location not found. Please check the spelling.");
        else {
            endBox.setSelectedItem(place);
            showMessage("Location found using Linear Search:\n" + place);
        }
    }

    // Dijkstra's shortest route feature.
    private void findRoute() {
        String start = (String) startBox.getSelectedItem();
        String end = (String) endBox.getSelectedItem();
        if (start.equals(end)) {
            JOptionPane.showMessageDialog(this, "Choose two different locations.");
            return;
        }
        CampusGraph.Route result = campus.dijkstra(start, end);
        currentRoute = result.path;
        map.setRoute(currentRoute);
        if (currentRoute.isEmpty()) {
            distanceLabel.setText("Distance: unavailable");
            timeLabel.setText("Estimated time: --");
            showMessage("No route is available. A road may be blocked.");
            return;
        }
        int minutes = Math.max(1, result.distance * 2);
        distanceLabel.setText("Distance: " + result.distance + " units");
        timeLabel.setText("Estimated time: " + minutes + " min");
        history.add(end);
        showMessage("Shortest route found using Dijkstra's Algorithm:\n\n"
                + String.join("  ->  ", currentRoute)
                + "\n\nTotal distance: " + result.distance + " units"
                + "\nEstimated time: " + minutes + " minutes");
    }

    // BFS traversal feature.
    private void showBFS() {
        String start = (String) startBox.getSelectedItem();
        showMessage("BREADTH-FIRST SEARCH (BFS)\nStarting point: " + start + "\n\n"
                + String.join("  ->  ", campus.bfs(start)));
    }

    // Bubble Sort feature.
    private void showSorted() {
        showMessage("LOCATIONS SORTED A-Z (BUBBLE SORT)\n\n"
                + String.join("\n", campus.bubbleSort()));
    }

    // Emergency navigation: route from Main Gate to Medical Center.
    private void emergency() {
        startBox.setSelectedItem("Main Gate");
        endBox.setSelectedItem("Medical Center");
        findRoute();
    }

    // Road blocking and restoration features.
    private void blockRoad() {
        String a = (String) startBox.getSelectedItem();
        String b = (String) endBox.getSelectedItem();
        if (campus.blockRoad(a, b)) {
            currentRoute.clear(); map.setRoute(currentRoute);
            showMessage("Road blocked between " + a + " and " + b
                    + ". Find a route again to see an alternative path.");
        } else JOptionPane.showMessageDialog(this,
                "These locations are not directly connected. Choose a connected pair.");
    }

    private void restoreRoads() {
        campus.restoreRoads();
        currentRoute.clear(); map.setRoute(currentRoute);
        showMessage("All roads have been restored successfully.");
    }

    // Queue: add request at the rear (FIFO).
    private void addRequest() {
        String request = helpField.getText().trim();
        if (request.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter a help request first.");
            return;
        }
        helpQueue.add(request);
        helpField.setText("");
        queueLabel.setText("Requests waiting: " + helpQueue.size());
        showMessage("Request added to Help Desk Queue:\n" + request
                + "\n\nRequests are served in FIFO order.");
    }

    // Queue: remove and serve the oldest request.
    private void serveRequest() {
        if (helpQueue.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No help requests are waiting.");
            return;
        }
        String request = helpQueue.remove();
        queueLabel.setText("Requests waiting: " + helpQueue.size());
        showMessage("Now serving the oldest request:\n" + request);
    }

    // ArrayList: navigation destinations are stored in order.
    private void showHistory() {
        if (history.isEmpty()) showMessage("Navigation history is empty. Find a route first.");
        else showMessage("NAVIGATION HISTORY (ARRAYLIST)\n\n" + String.join("\n", history));
    }

    private void showMessage(String message) { output.setText(message); }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CampusNavigationApp().setVisible(true));
    }
}
