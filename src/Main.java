/**
 * Demo driver class showing polymorphism through the Automobile interface
 * and the FuelType enum with a custom toString().
 */
public class Main {

    public static void main(String[] args) {
        // Create instances - note the interface type on the left
        Automobile car = new Car("Toyota", "Camry", 2024, 4);
        Automobile bike = new Motorbike("Harley-Davidson", "Sportster", 2023, false);
        Automobile truck = new Truck("Ford", "F-650", 2025, 12.5);

        // Store them in an array typed to the interface
        Automobile[] fleet = { car, bike, truck };

        System.out.println("=== Fleet Overview ===");
        for (Automobile auto : fleet) {
            System.out.println(auto.describe());
            System.out.println("  Wheels: " + auto.getNumberOfWheels());
            // toString() on the enum is called implicitly here:
            System.out.println("  Fuel:   " + auto.getFuelType());
            System.out.println();
        }

        System.out.println("=== FuelType Enum Demo (toString) ===");
        for (FuelType fuel : FuelType.values()) {
            // Explicit toString() call - shows the custom description
            System.out.println("  " + fuel.name() + " -> toString(): " + fuel.toString());
        }
        System.out.println();

        System.out.println("=== Start, Accelerate, Stop ===");
        for (Automobile auto : fleet) {
            auto.start();
            auto.accelerate(30);
            auto.accelerate(20);
            auto.stop();
            System.out.println();
        }
    }
}
