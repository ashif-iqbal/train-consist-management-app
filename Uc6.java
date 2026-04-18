import java.util.HashMap;
import java.util.Map;

public class Uc6 {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App - UC6 ===");

        // Create HashMap to store bogie -> capacity
        Map<String, Integer> bogieCapacity = new HashMap<>();

        // Insert key–value pairs (bogie → capacity)
        bogieCapacity.put("Sleeper", 72);
        bogieCapacity.put("AC Chair", 78);
        bogieCapacity.put("First Class", 24);

        // Iterate using entrySet()
        System.out.println("Bogie Capacity Details:");
        for (Map.Entry<String, Integer> entry : bogieCapacity.entrySet()) {
            String bogie = entry.getKey();
            int capacity = entry.getValue();

            System.out.println(bogie + " -> " + capacity);
        }

        // Example: Fast lookup
        String searchKey = "Sleeper";
        System.out.println("Capacity of " + searchKey + ": " + bogieCapacity.get(searchKey));
    }
}