abstract class Vehicle {
    final String registrationNumber;
    double rentalRate;
    Vehicle(String registrationNumber, double rentalRate) { this.registrationNumber = registrationNumber; this.rentalRate = rentalRate; }
    abstract double calculateRentalAmount(int days);
    void displayRental(int days) { System.out.println(registrationNumber + " rental for " + days + " days: " + calculateRentalAmount(days)); }
}
class Car extends Vehicle {
    Car(String number, double rate) { super(number, rate); }
    double calculateRentalAmount(int days) { return rentalRate * days + 500; }
}
class Bike extends Vehicle {
    Bike(String number, double rate) { super(number, rate); }
    double calculateRentalAmount(int days) { return rentalRate * days; }
}
public class Q4VehicleRental {
    public static void main(String[] args) {
        Vehicle car = new Car("CAR-101", 2000); Vehicle bike = new Bike("BIKE-202", 500);
        car.displayRental(3); bike.displayRental(3);
    }
}
