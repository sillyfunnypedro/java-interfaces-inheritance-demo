/**
 * Enum demonstrating:
 * - Fields and constructors in enums
 * - Custom toString() override
 * - Instance methods
 */
public enum FuelType {

    GASOLINE("Gasoline", 87, true),
    DIESEL("Diesel", 45, true),
    ELECTRIC("Electric", 0, false),
    HYBRID("Hybrid (Gas/Electric)", 87, true),
    HYDROGEN("Hydrogen Fuel Cell", 0, false);

    private final String displayName;
    private final int octaneRating;
    private final boolean producesEmissions;

    FuelType(String displayName, int octaneRating, boolean producesEmissions) {
        this.displayName = displayName;
        this.octaneRating = octaneRating;
        this.producesEmissions = producesEmissions;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getOctaneRating() {
        return octaneRating;
    }

    public boolean producesEmissions() {
        return producesEmissions;
    }

    /**
     * Custom toString() - returns a human-friendly description
     * instead of the default enum constant name (e.g. "GASOLINE").
     */
    @Override
    public String toString() {
        if (octaneRating > 0) {
            return displayName + " (octane " + octaneRating + ", "
                    + (producesEmissions ? "emits CO2" : "zero-emission") + ")";
        }
        return displayName + " (zero-emission)";
    }
}
