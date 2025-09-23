import java.security.PublicKey;
import java.util.ArrayList;
import java.util.List;

public class Garage
{
    private final List<Car> cars;
    private final List<Car> carsInService;

    public Garage()
    {
        this.cars = new ArrayList<>();
        this.carsInService = new ArrayList<>();
    }


    public List<Car> getCars() {
        return cars;
    }

    public void registerCar(Car car)
    {
        cars.add(car);
    }

    public List<Car> getCarsInService()
    {
        return carsInService;
    }

    public void addCarForService(Car car)
    {
        carsInService.add(car);
    }

    public void removeCarsFromService(Car car)
    {
        car.setCarMileageSinceLastService(0);
        car.setShouldServiceCar(false);
        carsInService.remove(car);
    }

}
