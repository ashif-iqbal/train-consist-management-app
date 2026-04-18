import java.util.ArrayList;
import java.util.List;

// Reusing Bogie class
class Bogie {
    String name;
    int capacity;

    Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }
}

public class Uc10 {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App - UC10 ===");

        // Create list of bogies
        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 78));
        bogies.add(new Bogie("First Class", 24));

        // Stream → map → reduce
        int totalCapacity = bogies.stream()
                .map(b -> b.capacity)        // extract capacities
                .reduce(0, Integer::sum);   // aggregate sum

        // Display result
        System.out.println("Total Seating Capacity: " + totalCapacity);
    }
}