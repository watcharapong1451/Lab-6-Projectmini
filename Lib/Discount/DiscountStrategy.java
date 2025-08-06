package Lib.Discount;

import Lib.CartItem;

public interface DiscountStrategy {

    abstract double calculatePrice(CartItem item);
}
