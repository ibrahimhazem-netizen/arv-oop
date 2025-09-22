public class Car {
    private final String model;
    private final String licenceNumber;
    private final Engine engine;
    private final String color;
    private double taxes = 360;


    public Car(String model, String licenceNumber, Engine engine, String color) {
        this.model = model;
        this.licenceNumber = licenceNumber;
        this.engine = engine;
        this.color = color;
    }

    public String getModel() {
        return model;
    }

    public String getLicenceNumber() {
        return licenceNumber;
    }

    public Engine getEngine() {
        return engine;
    }

    public String getColor() {
        return color;
    }

    public double getTaxes() {
        return taxes;
    }

    public void setTaxes(double taxes)
    {
        this.taxes = taxes;
    }

    public void startCar() {
        System.out.printf("Started car: %s with engine type %s \n", model, engine.getMake());
    }

    public void stopCar() {
        System.out.printf("Stopped car: %s with engine type %s \n", model, engine.getMake());
    }
}
