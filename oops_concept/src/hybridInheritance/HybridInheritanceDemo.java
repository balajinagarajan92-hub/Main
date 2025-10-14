package hybridInheritance;

class Vehicle 
{
    void run() 
    {
        System.out.println("Vehicle is running...");
    }
}

class Fuel 
{
    void fuelType() 
    {
        System.out.println("Fuel type: Petrol/Diesel");
    }
}

class Car extends Vehicle
{
    void carDetails()
    {
        System.out.println("This is a Car.");
    }
}

class ElectricCar extends Car
{
    void batteryCapacity()
    {
        System.out.println("Battery Capacity: 100 kWh");
    }
}

class HybridCar extends Car
{
    void hybridMode()
    {
        System.out.println("Hybrid mode: Petrol + Electric");
    }
}

public class HybridInheritanceDemo
{

	public static void main(String[] args) 
	{
		ElectricCar tesla = new ElectricCar();
        tesla.run();             
        tesla.carDetails();      
        tesla.batteryCapacity(); 

        System.out.println();

        HybridCar toyota = new HybridCar();
        toyota.run();        
        toyota.carDetails(); 
        toyota.hybridMode(); 
    }
}