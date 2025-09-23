public class BusDriver extends Driver {
    public BusDriver() {
        super("Björn Björnsson", 1, "Bus-license");
    }



    @Override
    public void startCar() {
        if (!(getCar() instanceof Bus)) {
            System.out.println("You are not allowed to drive anything other than a bus!!");
        } else {
            System.out.println("Engine started");
        }
    }
}
