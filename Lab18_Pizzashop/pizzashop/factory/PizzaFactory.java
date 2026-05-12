package pizzashop.factory;

import pizzashop.model.*;

/**
 * Factory Method загвар — пиццаны конкрет ангиудыг үүсгэх логикийг
 * нэг газарт төвлөрүүлнэ. Client (Main) зөвхөн Pizza интерфейстэй ажиллана.
 */
public class PizzaFactory {
    public Pizza createPizza(String type) {
        switch (type.toLowerCase()) {
            case "margherita": return new MargheritaPizza();
            case "pepperoni":  return new PepperoniPizza();
            case "veggie":     return new VeggiePizza();
            case "bbq":        return new BBQChickenPizza();
            default:
                throw new IllegalArgumentException("Medegdehgui pizza: " + type);
        }
    }
}
