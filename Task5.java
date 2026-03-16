class Notification{
    public void send(){
        System.out.println("Notification is send");
    }
}
class EmailNotification extends Notification{
    @Override
    public void send(){
        System.out.println("Notification send using Email");
    }
}
class SMSNotification extends Notification{
    @Override
    public void send(){
        System.out.println("Notification send using SMS");
    }
}
class PushNotification extends Notification{
    @Override
    public void send(){
        System.out.println("Notification send using Push notification");
    }
}

public class Task5 {
    public static void main(String[] args){
        Notification e = new EmailNotification();
        Notification s = new SMSNotification();
        Notification p = new PushNotification();
        e.send();
        s.send();
        p.send();
    }
}
