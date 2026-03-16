class Ride{
    public double calculateFare(double distance){
        return 0.0;
    }
}
class BikeRide extends Ride{
    @Override
    public double calculateFare(double distance){
        double ratePerKm= 50.0;
        return distance * ratePerKm;
    }
}
class CarRide extends Ride{
    @Override
    public double calculateFare(double distance){
        double ratePerKm= 100.0;
        return distance * ratePerKm;
    }
}
class LuxuryRide extends Ride{
    @Override
    public double calculateFare(double distance){
        double ratePerKm= 300.0;
        return distance * ratePerKm;
    }
}

public class Task9 {
    public static void main(String[] args){
        double distance = 12.5;

        Ride ride; // Ride reference variable

        ride = new BikeRide();
        System.out.println("Bike Ride Fare: Rs" + ride.calculateFare(distance));

        ride = new CarRide();
        System.out.println("Car Ride Fare: Rs" + ride.calculateFare(distance));

        ride = new LuxuryRide();
        System.out.println("Luxury Ride Fare: Rs" + ride.calculateFare(distance));
    }
}
