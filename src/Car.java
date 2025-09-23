public class Car {
    private final String model;
    private final String licenceNumber;
    private final Engine engine;
    private final String color;
    private double taxes = 360;
    private boolean shouldServiceCar;
    private int carMileageSinceLastService;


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

    public boolean isShouldServiceCar()
    {
        return shouldServiceCar;
    }

    public int getCarMileageSinceLastService()
    {
        return carMileageSinceLastService;
    }

    public void setShouldServiceCar(boolean shouldServiceCar)
    {
        this.shouldServiceCar = shouldServiceCar;
    }

    public void setCarMileageSinceLastService(int carMileage)
    {
        this.carMileageSinceLastService = carMileage;
    }
}
