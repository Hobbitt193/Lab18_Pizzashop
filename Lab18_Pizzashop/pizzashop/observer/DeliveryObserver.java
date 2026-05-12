package pizzashop.observer;

import pizzashop.Order;

public class DeliveryObserver implements OrderObserver {
    public void onNewOrder(Order order) {
        System.out.println("Hurgelt: " + order.getPizzaName() + " — 30 Minutiin daraa ochno.");
    }
}
