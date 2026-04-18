import java.util.LinkedHashSet;
import java.util.Set;

public class Uc5 {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App - UC5 ===");

        // Create LinkedHashSet to maintain order + uniqueness
        Set<String> trainFormation = new LinkedHashSet<>();

        // Add bogies
        trainFormation.add("Engine");
        trainFormation.add("Sleeper");
        trainFormation.add("Cargo");
        trainFormation.add("Guard");

        // Attempt to add duplicate
        trainFormation.add("Sleeper"); // Will be ignored

        // Display final formation
        System.out.println("Final Train Formation: " + trainFormation);
    }
}