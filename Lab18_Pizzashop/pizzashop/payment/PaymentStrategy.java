package pizzashop.payment;

/**
 * Strategy загварын интерфейс — төлбөрийн аргыг run-time-д солих боломж олгоно.
 */
public interface PaymentStrategy {
    boolean pay(double amount);
    String getName();
}
