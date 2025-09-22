public class Engine {
    private final double size;
    private final int horsePower;
    private final String make;
    private final String fuelType;


    public Engine(double size, int horsePower, String make, String fuelType) {
        this.size = size;
        this.horsePower = horsePower;
        this.make = make;
        this.fuelType = fuelType;
    }

    public double getSize() {
        return size;
    }

    public int getHorsePower() {
        return horsePower;
    }

    public String getMake() {
        return make;
    }

    public String getFuelType() {
        return fuelType;
    }
}
