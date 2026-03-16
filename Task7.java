class Restaurant{
    public double calculateDeliveryFee(double distance){
        return 0;
    }
}
class FastFoodRestaurant extends Restaurant{
    @Override
    public double calculateDeliveryFee(double distance){
        return distance*50; // Rs 50 per km
    }
}
class FineDiningRestaurant extends Restaurant{
    @Override
    public double calculateDeliveryFee(double distance){
        return distance * 60; //Rs 60 per km
    }
}
class CafeRestaurant extends Restaurant{
    @Override
    public double calculateDeliveryFee(double distance){
        return distance * 40; //Rs 40 per km
    }
}

public class Task7 {
    public static void main(String[] args){
        Restaurant fast = new FastFoodRestaurant();
        Restaurant dine = new FineDiningRestaurant();
        Restaurant cafe = new CafeRestaurant();
        System.out.println("the delivery fee of fast food restaurant is "+ fast.calculateDeliveryFee(2));
        System.out.println("the delivery fee of fine dining restaurant is "+ dine.calculateDeliveryFee(2));
        System.out.println("the delivery fee of cafe restaurant is "+ cafe.calculateDeliveryFee(2));
    }
}
