public class Volvo extends Car
{

    public Volvo(String model, String licenceNumber, String color)
    {
        super(model, licenceNumber, new DieselEngine(), color);
    }



    public void activateSafetyFeatures()
    {
        System.out.println("SafetyFeaturesActivated!");
    }

}
