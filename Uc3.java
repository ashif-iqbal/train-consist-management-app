import java.util.HashSet;
import java.util.Set;

public class Uc3 {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App - UC3 ===");

        // Create a HashSet to store unique bogie IDs
        Set<String> bogieIds = new HashSet<>();

        // Adding bogie IDs (duplicates will be ignored automatically)
        bogieIds.add("B1");
        bogieIds.add("B2");
        bogieIds.add("B3");
        bogieIds.add("B2"); // Duplicate
        bogieIds.add("B1"); // Duplicate

        // Display unique bogie IDs
        System.out.println("Unique Bogie IDs: " + bogieIds);

        // Demonstrate add() return behavior
        boolean added = bogieIds.add("B3"); // Already exists
        System.out.println("Was B3 added again? " + added);

        // Final state
        System.out.println("Final Bogie Set: " + bogieIds);
    }
}