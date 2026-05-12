package pizzashop.payment;

public class QpayPayment implements PaymentStrategy {
    private String phone;

    public QpayPayment(String phone) {
        this.phone = phone;
    }

    public boolean pay(double amount) {
        System.out.println("Qpay (" + phone + ") Deerees " + amount + "₮ Tulugdluu.");
        return true;
    }

    public String getName() { return "QPay"; }
}
