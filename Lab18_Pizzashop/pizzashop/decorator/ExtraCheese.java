package pizzashop.decorator;

import pizzashop.model.Pizza;

public class ExtraCheese extends PizzaDecorator {
    public ExtraCheese(Pizza pizza) { super(pizza); }

    public String getName() { return pizza.getName() + " + nemelt byslaga"; }
    public double getBasePrice() { return pizza.getBasePrice() + 2000; }
    public String getIngredients() { return pizza.getIngredients() + ", nemelt byslaga"; }
}
