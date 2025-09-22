public class Main
{
    public static void main(String[] main)
    {
        Volvo v40 = new Volvo("V40", "XYB123", "Red");
        Tesla model3 = new Tesla("model3", "MEB982", "Blue");
        Toyota auris = new Toyota("Auris", "GEB762", "White");

        v40.activateSafetyFeatures();
        model3.activateAutopilot();
        auris.activateSportMode();

        Garage garage = new Garage();
        garage.registerCar(model3);
        garage.registerCar(auris);
        garage.registerCar(v40);


        Tesla tesla = (Tesla) garage.getCars().get(0);


        System.out.println(garage.getCars().get(0) instanceof Tesla);
        System.out.println(garage.getCars().get(0) instanceof Toyota);




    }
}
