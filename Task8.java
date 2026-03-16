class SmartDevice{
    public void turnOn(){
        System.out.println("turning on a generic smart device ");
    }
}
class SmartLight extends SmartDevice{
    @Override
    public void turnOn(){
        System.out.println("Smart light is now ON. Brightness set to 70 percent");
    }
}
class SmartFan extends SmartDevice{
    @Override
    public void turnOn(){
        System.out.println("Smart fan is now ON. Speed set to medium");
    }
}
class SmartAC extends SmartDevice{
    @Override
    public void turnOn(){
        System.out.println("Smart AC is now ON. Temp set to 20 C");
    }
}

public class Task8 {
    public static void main(String[] args){
        SmartDevice[] dev = {
                new SmartLight(),
                new SmartFan(),
                new SmartAC()
        };
        for(SmartDevice smartDev : dev){
           smartDev.turnOn();
        }
    }
}
