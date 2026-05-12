package pizzashop.observer;

import pizzashop.Order;

/**
 * Observer загварын интерфейс — шинэ захиалга орсныг сонсогчдод мэдэгдэнэ.
 */
public interface OrderObserver {
    void onNewOrder(Order order);
}
