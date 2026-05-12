package pizzashop.decorator;

import pizzashop.model.Pizza;

/**
 * Decorator загварын суурь абстракт класс.
 * Pizza интерфейсийг implement хийж, дотроо Pizza объект агуулна.
 * Дэд классууд getBasePrice()-г нэмэлт үнийн хамт буцаана.
 */
public abstract class PizzaDecorator implements Pizza {
    protected Pizza pizza;

    public PizzaDecorator(Pizza pizza) {
        this.pizza = pizza;
    }
}
