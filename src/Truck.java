/**
 * Concrete class representing a Truck.
 * Inherits shared behavior from AbstractAutomobile.
 */
public class Truck extends AbstractAutomobile {

    private double payloadCapacityTons;

    public Truck(String make, String model, int year, double payloadCapacityTons) {
        super(make, model, year);
        this.payloadCapacityTons = payloadCapacityTons;
    }

    @Override
    public int getNumberOfWheels() {
        return 6;
    }

    @Override
    public FuelType getFuelType() {
        return FuelType.DIESEL;
    }

    public double getPayloadCapacityTons() {
        return payloadCapacityTons;
    }

    @Override
    public String describe() {
        return super.describe() + " (Truck, " + payloadCapacityTons + "t payload)";
    }
}
