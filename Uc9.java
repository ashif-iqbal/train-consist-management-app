import java.util.*;
import java.util.stream.Collectors;

// Reusing Bogie class (extended with category)
class Bogie {
    String name;
    int capacity;
    String category; // New field for grouping

    Bogie(String name, int capacity, String category) {
        this.name = name;
        this.capacity = capacity;
        this.category = category;
    }

    @Override
    public String toString() {
        return name + " (" + capacity + ")";
    }
}

public class Uc9 {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App - UC9 ===");

        // Create list of bogies
        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper", 72, "Passenger"));
        bogies.add(new Bogie("AC Chair", 78, "Passenger"));
        bogies.add(new Bogie("First Class", 24, "Passenger"));
        bogies.add(new Bogie("Cargo", 100, "Freight"));
        bogies.add(new Bogie("Parcel", 80, "Freight"));

        System.out.println("All Bogies: " + bogies);

        // Stream → groupingBy → Map
        Map<String, List<Bogie>> groupedBogies = bogies.stream()
                .collect(Collectors.groupingBy(b -> b.category));

        // Display grouped result
        System.out.println("\nGrouped Bogies:");
        for (Map.Entry<String, List<Bogie>> entry : groupedBogies.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}