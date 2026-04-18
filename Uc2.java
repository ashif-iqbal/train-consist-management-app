import java.util.ArrayList;
import java.util.List;

public class Uc2 {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App - UC2 ===");

        // Create ArrayList for passenger bogies
        List<String> passengerBogies = new ArrayList<>();

        // Add bogies (CREATE operation)
        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");

        // Display bogies after insertion (READ)
        System.out.println("Bogies after addition: " + passengerBogies);

        // Remove a bogie (DELETE)
        passengerBogies.remove("AC Chair");
        System.out.println("Bogies after removal of AC Chair: " + passengerBogies);

        // Check existence (READ)
        boolean exists = passengerBogies.contains("Sleeper");
        System.out.println("Does Sleeper exist? " + exists);

        // Final state
        System.out.println("Final bogie list: " + passengerBogies);
    }
}