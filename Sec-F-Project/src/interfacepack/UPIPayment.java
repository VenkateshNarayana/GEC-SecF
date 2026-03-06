package interfacepack;

public class UPIPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.printf("\nAmount: " + amount + " paid using UPI.");
        // Add logic to process UPI payment here
    }

}
