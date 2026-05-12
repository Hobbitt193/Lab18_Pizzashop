package pizzashop;

import pizzashop.decorator.*;
import pizzashop.factory.PizzaFactory;
import pizzashop.logger.OrderLogger;
import pizzashop.model.Pizza;
import pizzashop.observer.DeliveryObserver;
import pizzashop.observer.KitchenObserver;
import pizzashop.payment.*;

public class Main {
    public static void main(String[] args) {

        PizzaFactory factory = new PizzaFactory();
        OrderLogger logger = OrderLogger.getInstance();

        // ─────────────────────────────────────────────
        // ХЭСЭГ 1 — Factory Method тест
        // ─────────────────────────────────────────────
        System.out.println("=== Factory Method test ===");
        String[] types = {"margherita", "pepperoni", "veggie", "bbq"};
        for (String t : types) {
            Pizza p = factory.createPizza(t);
            System.out.println(p.getName() + ": " + p.getBasePrice() + "₮");
            System.out.println("  Nairlaga: " + p.getIngredients());
        }

        System.out.println("\n=== Decorator test ===");
        // Margherita + бяслаг + мөөг = 15000 + 2000 + 1500 = 18500₮
        Pizza order1 = new Mushroom(new ExtraCheese(factory.createPizza("margherita")));
        System.out.println(order1.getName() + " → " + order1.getBasePrice() + "₮");

        // BBQ + оливс + халуун чинжүү = 22000 + 1000 + 1200 = 24200₮
        Pizza order2 = new Jalapeno(new Olives(factory.createPizza("bbq")));
        System.out.println(order2.getName() + " → " + order2.getBasePrice() + "₮");

        // ─────────────────────────────────────────────
        // ХЭСЭГ 4 — Singleton баталгаажуулалт
        // ─────────────────────────────────────────────
        System.out.println("\n=== Singleton test ===");
        OrderLogger a = OrderLogger.getInstance();
        OrderLogger b = OrderLogger.getInstance();
        System.out.println("Same instance? " + (a == b)); // true
        a.log("Event 1");
        b.log("Event 2");
        System.out.println("History size: " + a.size()); // 2

        // ─────────────────────────────────────────────
        // ИНТЕГРАЦ — Бүрэн захиалга
        // ─────────────────────────────────────────────
        System.out.println("\n=== Zahialga 1: Margherita + Byslaga + Muug, Belen ===");
        Pizza pz1 = new Mushroom(new ExtraCheese(factory.createPizza("margherita")));
        Order o1 = new Order(pz1);
        o1.addObserver(new KitchenObserver());    // BONUS Observer
        o1.addObserver(new DeliveryObserver());   // BONUS Observer
        o1.setPaymentMethod(new CashPayment());
        o1.checkout();

        System.out.println("---");

        System.out.println("\n=== Zahialga 2: BBQ + Olives + Haluun chinjuu, kart ===");
        Pizza pz2 = new Jalapeno(new Olives(factory.createPizza("bbq")));
        Order o2 = new Order(pz2);
        o2.addObserver(new KitchenObserver());    // BONUS Observer
        o2.setPaymentMethod(new CardPayment("1234567890123456"));
        o2.checkout();

        System.out.println("---");

        System.out.println("\n=== Zahialga 3: Pepperoni, QPay ===");
        Pizza pz3 = factory.createPizza("pepperoni");
        Order o3 = new Order(pz3);
        o3.setPaymentMethod(new QpayPayment("9911-2233"));
        o3.checkout();

        System.out.println("\n===");
        System.out.println("Niit log bichleg: " + logger.size());

        // ─────────────────────────────────────────────
        // BONUS — Adapter загвар тест
        // ─────────────────────────────────────────────
        System.out.println("\n=== Adapter test (ReceiptPrinterAdapter) ===");
        Printer printer = new ReceiptPrinterAdapter();
        printer.print("--- Tasalbar ---");
        printer.print("Zahialga: " + pz1.getName());
        printer.print("Niit: " + pz1.getBasePrice() + "₮");
        printer.print("Bayarlalaа!");
    }
}
