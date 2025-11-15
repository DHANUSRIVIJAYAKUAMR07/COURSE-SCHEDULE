import java.util.*;

public class CourseScheduleGraph {

    private Map<String, List<String>> graph;   
    private Map<String, Integer> duration;    

    public CourseScheduleGraph() {
        graph = new HashMap<>();
        duration = new HashMap<>();
    }

    // Add a new course node
    public void addCourse(String course, int hours) {
        graph.putIfAbsent(course, new ArrayList<>());
        duration.put(course, hours);
    }

    // Add a directed edge (A → B means A must be done before B)
    public void addPrerequisite(String prereq, String nextCourse) {
        graph.putIfAbsent(prereq, new ArrayList<>());
        graph.putIfAbsent(nextCourse, new ArrayList<>());
        graph.get(prereq).add(nextCourse);
    }

    // Print all courses with durations
    public void printCourses() {
        System.out.println("\n📚 List of Courses with Duration:");
        System.out.println("--------------------------------------------");
        for (String course : duration.keySet()) {
            System.out.printf("%-20s : %d hours%n", course, duration.get(course));
        }
        System.out.println("--------------------------------------------");
    }

    // Print the adjacency list (graph view)
    public void printGraph() {
        System.out.println("\n🎨 Course Graph Representation (Adjacency List):");
        System.out.println("--------------------------------------------");
        for (String course : graph.keySet()) {
            List<String> neighbors = graph.get(course);
            if (neighbors.isEmpty())
                System.out.println(course + " → (no dependencies)");
            else
                System.out.println(course + " → " + String.join(", ", neighbors));
        }
        System.out.println("--------------------------------------------");
    }

    // Kahn’s Algorithm to check if all courses can be finished
    public void kahnAlgorithmCheck() {
        Map<String, Integer> inDegree = new HashMap<>();
        for (String course : graph.keySet()) inDegree.put(course, 0);

        // Calculate in-degrees
        for (String c : graph.keySet()) {
            for (String neighbor : graph.get(c)) {
                inDegree.put(neighbor, inDegree.getOrDefault(neighbor, 0) + 1);
            }
        }

        Queue<String> queue = new LinkedList<>();
        for (String c : inDegree.keySet()) {
            if (inDegree.get(c) == 0)
                queue.add(c);
        }

        List<String> order = new ArrayList<>();
        int visitedCount = 0;

        System.out.println("\n🔍 Step-by-Step Trace (Kahn’s Algorithm):");
        System.out.println("--------------------------------------------");
        while (!queue.isEmpty()) {
            String current = queue.poll();
            System.out.println("➡️ Processing: " + current);
            order.add(current);
            visitedCount++;

            for (String next : graph.get(current)) {
                inDegree.put(next, inDegree.get(next) - 1);
                if (inDegree.get(next) == 0) {
                    System.out.println("   ↳ " + next + " added to queue (in-degree = 0)");
                    queue.add(next);
                }
            }
        }
        System.out.println("--------------------------------------------");

        // Check if all courses processed
        if (visitedCount == graph.size()) {
            System.out.println("✅ All courses can be completed (No cycle detected).");
            System.out.println("\n🧩 Valid Course Completion Order:");
            int i = 1;
            for (String c : order) {
                System.out.println(i++ + ". " + c + " (" + duration.get(c) + " hrs)");
            }
        } else {
            System.out.println("❌ Cannot finish all courses (Cycle detected).");
        }
    }

    // Check if total duration is within a limit (e.g., 40 hours)
    public void checkWorkload() {
        int total = 0;
        for (int hrs : duration.values()) total += hrs;

        System.out.println("\n🧠 Checking Workload Feasibility:");
        System.out.println("--------------------------------------------");
        System.out.println("Total Duration of All Courses: " + total + " hours");
        if (total <= 40)
            System.out.println("✅ Workload is manageable (within 40 hours).");
        else
            System.out.println("⚠️ Total workload exceeds 40 hours — may cause overlap!");
        System.out.println("--------------------------------------------");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CourseScheduleGraph graph = new CourseScheduleGraph();

        System.out.println("====== COURSE SCHEDULE GRAPH SYSTEM ======");
        System.out.print("Enter total number of courses: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("\nEnter course name " + (i + 1) + ": ");
            String course = sc.nextLine();
            System.out.print("Enter duration (hours) for " + course + ": ");
            int hrs = sc.nextInt();
            sc.nextLine();
            graph.addCourse(course, hrs);
        }

        System.out.print("\nEnter number of prerequisite pairs: ");
        int p = sc.nextInt();
        sc.nextLine();

        System.out.println("(Enter each pair as: CourseA CourseB → A must be done before B)");
        for (int i = 0; i < p; i++) {
            System.out.print("Enter prerequisite " + (i + 1) + ": ");
            String a = sc.next();
            String b = sc.next();
            sc.nextLine();
            graph.addPrerequisite(a, b);
        }

        // Display Graph Details
        graph.printCourses();
        graph.printGraph();

        // Run Kahn’s Algorithm
        graph.kahnAlgorithmCheck();

        // Check Workload
        graph.checkWorkload();

        sc.close();
    }
}
