import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {
    public static void main(String[] args) {
        // Create a HashMap to store student IDs and names
        HashMap<Integer, String> students = new HashMap<>();

        // Insert key-value pairs (student ID -> student name)
        students.put(1, "Kanak");
        students.put(2, "Aarya" );
        students.put(3, "Swarali");
        students.put(4, "Shrawani");

        // Iterate over the HashMap using entrySet()
        System.out.println("Student ID : Student Name");
        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
