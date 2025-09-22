import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Garage
{
    private final List<Car> cars;

    public Garage()
    {
        this.cars = new ArrayList<>();
    }


    public List<Car> getCars() {
        return cars;
    }

    public void registerCar(Car car)
    {
        cars.add(car);
    }


}
