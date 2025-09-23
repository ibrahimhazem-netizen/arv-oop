public class Toyota extends Car
{

    public Toyota(String model, String licenceNumber, String color)
    {
        super(model, licenceNumber, new PetrolEngine(), color);
    }

    public void activateSportMode()
    {
        System.out.println("Sport mode activated!");
    }

}
