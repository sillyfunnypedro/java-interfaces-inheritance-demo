/**
 * Interface defining the contract for all automobiles.
 */
public interface Automobile {

    String getMake();

    String getModel();

    int getYear();

    int getNumberOfWheels();

    FuelType getFuelType();

    void start();

    void stop();

    void accelerate(int mph);

    String describe();
}
