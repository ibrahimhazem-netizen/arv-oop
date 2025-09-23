public class Main
{
    public static void main(String[] main)
    {

        Driver driver = new Driver("Bill", 10, "Taxi");

        TruckDriver truckDriver = new TruckDriver();
        BusDriver busDriver = new BusDriver();

        Volvo v40 = new Volvo("V40", "XYB123", "Red");
        Tesla model3 = new Tesla("model3", "MEB982", "Blue");
        Toyota auris = new Toyota("Auris", "GEB762", "White");

        Truck firstTruck = new Truck("GOB12B");
        Truck secondTruck = new Truck("GEB12B");
        Truck thirdTruck = new Truck("GYB12B");

        Bus firstBus = new Bus("LOP90E");
        Bus secondBus = new Bus("LEP90E");

        Garage garage = new Garage();
        garage.registerCar(model3);
        garage.registerCar(auris);
        garage.registerCar(v40);


        driver.setCar(firstBus);

        driver.startCar();
        driver.setCar(v40);
        driver.startCar();

        truckDriver.setCar(v40);
        truckDriver.startCar();
        truckDriver.setCar(firstTruck);
        truckDriver.startCar();


        busDriver.setCar(firstTruck);
        busDriver.startCar();
        busDriver.setCar(firstBus);
        busDriver.startCar();

        busDriver.getCar().setCarMileageSinceLastService(10000);
        if (busDriver.getCar().getCarMileageSinceLastService() >= 10000)
        {
            busDriver.getCar().setShouldServiceCar(true);
            garage.addCarForService(busDriver.getCar());
        }


        busDriver.drive();
        garage.removeCarsFromService(busDriver.getCar());
        busDriver.drive();




    }
}
