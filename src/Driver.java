public class Driver {
    private final String name;
    private final int yearsOfExperience;
    private final String driverLicenseType;
    private Car car;

    public Driver(String name, int yearsOfExperience, String driverLicenseType)
    {
        this.name = name;
        this.yearsOfExperience = yearsOfExperience;
        this.driverLicenseType = driverLicenseType;
        this.car = null;
    }

    public String getName() {
        return name;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public String getDriverLicenseType() {
        return driverLicenseType;
    }

    public Car getCar()
    {
        return car;
    }

    public void setCar(Car car)
    {
        this.car = car;
    }

    public void startCar()
    {
        if (car instanceof Bus || car instanceof Truck)
        {
            System.out.println("You are only allowed to driver regular cars");
        }else
        {
            System.out.println("Engine started");
        }
    }

    public void stopCar()
    {
        System.out.println("Stopped car");
    }

    public void drive()
    {
        if (getCar().isShouldServiceCar())
        {
            System.out.println("Vehicle is in service");
        }else
        {
            System.out.println("You start driving!!!");
        }
    }
}
