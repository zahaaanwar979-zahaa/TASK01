import java.util.TreeMap;
import java.util.Map;

class StudentScoreManager {

    private TreeMap<String, Integer> studentScores = new TreeMap<>();

    // Add or update score
    public void addOrUpdateScore(String name, int score) {
        studentScores.put(name, score);
        System.out.println("Record added/updated: " + name + " -> " + score);
    }

    // Remove student
    public void removeStudent(String name) {
        if (studentScores.remove(name) != null) {
            System.out.println("Student removed: " + name);
        } else {
            System.out.println("Student not found: " + name);
        }
    }

    // Get score of a student
    public Integer getScore(String name) {
        return studentScores.get(name);
    }

    // Display all students in sorted order
    public void displayAllStudents() {
        System.out.println("\nStudent Records:");

        for (Map.Entry<String, Integer> entry : studentScores.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    // Display students within a name range
    public void displayStudentsInRange(String start, String end) {
        System.out.println("\nStudents from " + start + " to " + end + ":");

        for (Map.Entry<String, Integer> entry :
                studentScores.subMap(start, true, end, true).entrySet()) {

            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}

public class task02
{

    public static void main(String[] args) {

        StudentScoreManager manager = new StudentScoreManager();

        manager.addOrUpdateScore("Ali", 85);
        manager.addOrUpdateScore("Ahmed", 92);
        manager.addOrUpdateScore("Bilal", 78);
        manager.addOrUpdateScore("Zain", 88);

        manager.displayAllStudents();

        System.out.println("\nScore of Ahmed: "
                + manager.getScore("Ahmed"));

        manager.displayStudentsInRange("A", "M");

        manager.removeStudent("Bilal");

        manager.displayAllStudents();
    }
}