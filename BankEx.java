package adv_java;

import com.scaler.test.Payment;

interface payment{
    void pay();

    default void promoCode(int num){
        System.out.println("Promocode Appplied "+ num);
    }

    static void paymentInfo(){
        System.out.println("after entering the otp you have to wait for while");
    }

}

class Creaditcard implements payment{

    @Override
    public void pay() {
        System.out.println("done payment through CreaditCard");
    }
}
class Upi implements payment{
    @Override
    public void pay() {
        System.out.println("done payment through UPI");
    }
}

// default -> behaviour shared by all payments apply promocode automatically
// static -> utility/helper show payment guidelines/logging

public class BankEx {
    public static void main(String[] args) {

        payment.paymentInfo(); //static method of interface

        Creaditcard c = new Creaditcard();
        c.pay();
        c.promoCode(100);
    }
}
