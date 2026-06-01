/**
 * Concrete class representing a Motorbike.
 * Inherits shared behavior from AbstractAutomobile.
 */
public class Motorbike extends AbstractAutomobile {

    private boolean hasSidecar;

    public Motorbike(String make, String model, int year, boolean hasSidecar) {
        super(make, model, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public int getNumberOfWheels() {
        return hasSidecar ? 3 : 2;
    }

    @Override
    public FuelType getFuelType() {
        return FuelType.GASOLINE;
    }

    public boolean hasSidecar() {
        return hasSidecar;
    }

    @Override
    public String describe() {
        String sidecar = hasSidecar ? " with sidecar" : "";
        return super.describe() + " (Motorbike" + sidecar + ")";
    }
}
