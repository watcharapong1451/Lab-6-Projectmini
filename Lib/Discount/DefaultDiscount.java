package Lib.Discount;

import Lib.CartItem;

public class DefaultDiscount implements DiscountStrategy {

    @Override
    public double calculatePrice(CartItem item) {
        return item.getProduct().getPrice() * item.getQuantity();
    }

}