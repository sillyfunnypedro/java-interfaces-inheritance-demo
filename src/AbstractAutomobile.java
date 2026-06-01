/**
 * Abstract base class providing shared implementation for all automobiles.
 * Demonstrates how an abstract class can partially implement an interface
 * while leaving specific details to subclasses.
 *
 * Note: getFuelType() now returns a FuelType enum, whose toString()
 * provides a rich human-readable description automatically.
 */
public abstract class AbstractAutomobile implements Automobile {

    protected String make;
    protected String model;
    protected int year;
    protected boolean running;
    protected int currentSpeed;

    public AbstractAutomobile(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.running = false;
        this.currentSpeed = 0;
    }

    @Override
    public String getMake() {
        return make;
    }

    @Override
    public String getModel() {
        return model;
    }

    @Override
    public int getYear() {
        return year;
    }

    @Override
    public void start() {
        if (!running) {
            running = true;
            System.out.println(describe() + " started.");
        } else {
            System.out.println(describe() + " is already running.");
        }
    }

    @Override
    public void stop() {
        if (running) {
            running = false;
            currentSpeed = 0;
            System.out.println(describe() + " stopped.");
        } else {
            System.out.println(describe() + " is already stopped.");
        }
    }

    @Override
    public void accelerate(int mph) {
        if (!running) {
            System.out.println("Cannot accelerate - " + describe() + " is not running.");
            return;
        }
        currentSpeed += mph;
        System.out.println(describe() + " accelerating to " + currentSpeed + " mph.");
    }

    @Override
    public String describe() {
        return year + " " + make + " " + model;
    }
}
