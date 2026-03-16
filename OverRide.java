class Payment{
    public void processPayment(){
        System.out.println("there are lot of different payment methods available");
    }
}
class CreditCard extends Payment{
    @Override
    public void processPayment(){
        System.out.println("credit card method ");
    }
}
class DebitCard extends Payment{
    @Override
    public void processPayment(){
        System.out.println("debit card method ");
    }
}
class PayPal extends Payment{
    @Override
    public void processPayment(){
        System.out.println("pay pal method ");
    }
}

public class OverRide {
    public static void main(String[] args){
        Payment c = new CreditCard();
        Payment d =new DebitCard();
        Payment p = new PayPal();
        c.processPayment();
        d.processPayment();
        p.processPayment();

    }
}
