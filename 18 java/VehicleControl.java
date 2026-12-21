class Vehicle
{
    protected void startEngine()
    {
        System.out.println("Engine started");
    }
    protected double calculateMileage()
    {
        return 0;
    }
    public void displayVehicleDetails()
    {
        System.out.println("Vehicle");
    }

    public final void serviceVehicle()
    {
        System.out.println("Vehicle service completed");
    }
}
class PetrolCar extends Vehicle
{
    protected void startEngine()
    {
        System.out.println("Petrol engine started");
    }

    public double calculateMileage()
    {
        return 300.0/20;
    }

    public void displayVehicleDetails()
    {
        System.out.println("Petrol car - mileage in km/litre");
    }
}
class ElectricCar extends Vehicle
{
    protected void startEngine()
    {
        System.out.println("Electric motor started");
    }

    public double calculateMileage()
    {
        return 300.0/50;
    }

    public void displayVehicleDetails()
    {
        System.out.println("Electric car - mileage in km/kWh");
    }
}
class HybridCar extends Vehicle
{
    protected void startEngine()
    {
        System.out.println("Petrol engine and electric motor started");
    }

    public double calculateMileage()
    {
        return 200.0/10;
    }

    public void displayVehicleDetails()
    {
        System.out.println("Hybrid car - petrol mileage in km/litre");
        // Report electric efficiency separately because litres and kWh differ.
        System.out.println("Electric mileage: "+100.0/20+" km/kWh");
    }
}

class VehicleControl
{
    public static void main(String[]args)
    {
        Vehicle obj[]={new PetrolCar(),new ElectricCar(),new HybridCar()};
        for (int i=0 ; i<obj.length ; i++)
        {
            obj[i].startEngine();
            obj[i].displayVehicleDetails();
            System.out.println("Mileage: "+obj[i].calculateMileage());
            obj[i].serviceVehicle();
            System.out.println();
        }
    }
}