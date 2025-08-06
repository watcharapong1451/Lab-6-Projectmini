package Lib.Discount;
import Lib.CartItem;

public class BulkDiscountStrategy implements DiscountStrategy {
    private final int mumQuantity;
    private final double discountPercent;

    public BulkDiscountStrategy(int mumQuantity, double discountPercent) {
        this.mumQuantity = mumQuantity;
        this.discountPercent = discountPercent;
    }

    @Override
    public double calculatePrice(CartItem item) {
        double OriPrice = item.getProduct().getPrice() * item.getQuantity();
        if (item.getQuantity() >= mumQuantity) {
            return OriPrice * (1.0 - discountPercent);
        }
        return OriPrice;
    }
}