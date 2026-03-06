package interfacepack;

public class TestPaymentInterface {
    public static void main(String[] args) {
        UPIPayment upiPayment = new UPIPayment();
        upiPayment.pay(1000.00);

        Payment payment = new UPIPayment();
        payment.pay(1000.00);

        Payment pObjPayment;
        pObjPayment = upiPayment;
        pObjPayment.pay(800);
    }
}
