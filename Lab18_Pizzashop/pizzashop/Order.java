package pizzashop;

import java.util.ArrayList;
import java.util.List;
import pizzashop.logger.OrderLogger;
import pizzashop.model.Pizza;
import pizzashop.observer.OrderObserver;
import pizzashop.payment.PaymentStrategy;

/**
 * Захиалгын класс — Strategy болон Observer загваруудыг ашиглана.
 * Singleton OrderLogger-ийг дуудаж үйл явдлуудыг бүртгэнэ.
 */
public class Order {
    private Pizza pizza;
    private PaymentStrategy payment;
    // BONUS: Observer жагсаалт
    private List<OrderObserver> observers = new ArrayList<>();

    public Order(Pizza pizza) {
        this.pizza = pizza;
    }

    // Strategy: run-time-д төлбөрийн аргыг солино
    public void setPaymentMethod(PaymentStrategy p) {
        this.payment = p;
    }

    // BONUS: Observer нэмэх
    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    // BONUS: бүх observer-т мэдэгдэх
    private void notifyObservers() {
        for (OrderObserver o : observers) {
            o.onNewOrder(this);
        }
    }

    public String getPizzaName() {
        return pizza.getName();
    }

    public void checkout() {
        if (payment == null) {
            throw new IllegalStateException("Tulburiin arga songoogui!");
        }

        double total = pizza.getBasePrice();
        OrderLogger logger = OrderLogger.getInstance();

        logger.log("Shine zahialga: " + pizza.getName());
        System.out.println("zahialga: " + pizza.getName());
        System.out.println("Nairlaga: " + pizza.getIngredients());
        System.out.println("Une: " + total + "₮");

        // BONUS: Observer-уудад мэдэгдэх
        notifyObservers();

        boolean success = payment.pay(total);
        if (success) {
            logger.log("Tulbur: " + payment.getName() + " — " + total + "₮");
            logger.log("Zahialga amjilttai bolloo");
        }
    }
}
