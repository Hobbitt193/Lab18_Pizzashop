package pizzashop.payment;

public class CashPayment implements PaymentStrategy {
    public boolean pay(double amount) {
        System.out.println("Beleneer " + amount + "₮ tulugdluu.");
        return true;
    }
    public String getName() { return "Beleneer"; }
}
