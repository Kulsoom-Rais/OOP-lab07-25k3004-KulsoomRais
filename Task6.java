class Transport {
    public void fare(){
        System.out.println("transport fare");
    }
}
class Bus extends Transport{
    @Override
    public void fare(){
        int passenger = 2;
        int farePerPerson = 50;
        System.out.println("Bus fare is Rs. " + (passenger*farePerPerson));
    }

}
class Train extends Transport{
    @Override
    public void fare(){
        int passenger = 3;
        int farePerPerson = 100;
        System.out.println("Train fare is Rs. "+ (passenger * farePerPerson));
    }

}
class Taxi extends Transport{
    @Override
    public void fare(){
       int distance = 10;
       int rate = 200;
        System.out.println("Taxi fare is Rs. " +(distance*rate));
    }

}

public class Task6 {
    public static void main(String[] args) {
        Transport t1 = new Bus();
        Transport t2 = new Train();
        Transport t3 = new Taxi();
        t1.fare();
        t2.fare();
        t3.fare();

    }

}
