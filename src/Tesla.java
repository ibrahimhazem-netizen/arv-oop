public class Tesla extends Car
{

    public Tesla(String model, String licenceNumber, String color)
    {
        super(model, licenceNumber, new ElectricEngine(), color);
    }

    public void activateAutopilot()
    {
        System.out.println("Autopilot activated!");
    }


}

