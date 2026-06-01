/**
 * Concrete class representing a Car.
 * Inherits shared behavior from AbstractAutomobile.
 */
public class Car extends AbstractAutomobile {

    private int numberOfDoors;

    public Car(String make, String model, int year, int numberOfDoors) {
        super(make, model, year);
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public int getNumberOfWheels() {
        return 4;
    }

    @Override
    public FuelType getFuelType() {
        return FuelType.GASOLINE;
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    @Override
    public String describe() {
        return super.describe() + " (Car, " + numberOfDoors + "-door)";
    }
}
