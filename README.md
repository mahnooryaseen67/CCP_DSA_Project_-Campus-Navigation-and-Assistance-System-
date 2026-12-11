# CCP_DSA_Project_-Campus-Navigation-and-Assistance-System-
# 🏫 Campus Navigation and Assistance System

A Java-based Campus Navigation and Assistance System developed using Data Structures and Algorithms (DSA). This application helps students and visitors find campus locations, calculate shortest routes, navigate to emergency facilities, and manage help desk requests through an interactive graphical user interface.

## 📌 Project Overview

The Campus Navigation and Assistance System provides an easy way to navigate predefined campus locations.

The system represents campus buildings and roads using a Graph data structure and uses different searching, sorting, and traversal algorithms to perform navigation operations.

It is developed using Java Swing and provides a user-friendly desktop interface.

## ✨ Features

- **Location Search:** Find campus locations using Linear Search.
- **Shortest Route:** Calculate the shortest path using Dijkstra's Algorithm.
- **Campus Map:** Display campus buildings and highlight selected routes.
- **BFS Traversal:** Visit connected campus locations using Breadth-First Search.
- **Location Sorting:** Arrange campus locations alphabetically using Bubble Sort.
- **Emergency Navigation:** Find a route from Main Gate to Medical Center.
- **Road Blocking:** Block selected roads between directly connected locations.
- **Road Restoration:** Restore all blocked roads.
- **Help Desk:** Manage assistance requests using a FIFO Queue.
- **Navigation History:** Store previously selected destinations using ArrayList.

## 🛠️ Technologies Used

- Programming Language: Java
- GUI: Java Swing
- IDE: Visual Studio Code (VS Code)
- Java Libraries: Swing, AWT, and Java Collections Framework

## 📚 Data Structures and Algorithms

| Data Structure / Algorithm | Purpose |
|---|---|
| Graph | Represents campus locations and roads |
| Dijkstra's Algorithm | Finds the shortest route |
| Breadth-First Search (BFS) | Traverses connected locations |
| Linear Search | Searches for campus locations |
| Bubble Sort | Sorts locations alphabetically |
| Queue | Manages help desk requests using FIFO |
| ArrayList | Stores navigation history |
| HashMap | Stores distances and previous locations |
| HashSet | Tracks visited locations |

## 🏢 Campus Locations

The application contains nine predefined campus locations:

1. Main Gate
2. Cafeteria
3. Admin Office
4. Computer Science Block
5. Library
6. Science Block
7. Parking
8. Auditorium
9. Medical Center

## 📂 Project Structure

```text
Campus-Navigation-System/
│
├── CampusNavigationApp.java
├── CampusGraph.java
├── CampusMapPanel.java
└── README.md
```

## ⚙️ Installation and Setup

### Requirements

- Java Development Kit (JDK)
- Visual Studio Code
- Java Extension Pack for VS Code

### Step 1: Clone the Repository

Open the VS Code terminal and run:

```bash
git clone YOUR_GITHUB_REPOSITORY_LINK
```

### Step 2: Open the Project

Open the downloaded project folder in Visual Studio Code.

### Step 3: Compile the Java Files

Open the terminal inside the project folder and run:

```bash
javac *.java
```

### Step 4: Run the Application

Execute the following command:

```bash
java CampusNavigationApp
```

The Campus Navigation and Assistance System dashboard will open.

## 🖥️ How to Use

1. Open the application.
2. Select a starting location.
3. Select a destination.
4. Click **Find Route** to calculate the shortest route.
5. View the highlighted route on the campus map.
6. Use BFS Traversal to explore connected locations.
7. Use Sort Locations to display locations alphabetically.
8. Use Emergency Navigation to find the Medical Center.
9. Use Road Control to block or restore roads.
10. Use the Help Desk Queue to add and serve assistance requests.
11. Open History to view previously selected destinations.

## 📊 Project Limitations

- The application uses predefined campus locations and road distances.
- Live GPS tracking is not implemented or required.
- An external database is not required.
- Estimated travel time is calculated using a fixed rate of two minutes per distance unit.
- The application is designed for a predefined campus map.

## 🚀 Future Enhancements

- Real-time GPS navigation.
- Database integration.
- Additional campus buildings.
- More detailed campus maps.
- Dynamic road updates.

## 👩‍💻 Project Information

**Project Name:** Campus Navigation and Assistance System

**Course:** Data Structures and Algorithms

**Programming Language:** Java

**Institute:** Hyderabad Institute for Technology and Management Sciences (HITMS)

**Developed By:** 

- Student Name: Mahnoor Shaikh Yaseen
- Roll Number: 25BSSW025
- Semester: 3rd

## 📄 License

This project is developed for academic and educational purposes as part of a Data Structures and Algorithms course project.

