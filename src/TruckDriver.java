public class TruckDriver extends Driver {
    public TruckDriver() {
        super("Kalle Larsson", 10, "Truck-License");
    }


    @Override
    public void startCar() {
        if (!(getCar() instanceof Truck)) {
            System.out.println("You are only allowed to drive a Truck!!");
        }
        else {
            System.out.println("Engine started");
        }
    }
}
