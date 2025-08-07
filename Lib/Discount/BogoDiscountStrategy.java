package Lib.Discount;

import Lib.CartItem;

public class BogoDiscountStrategy implements DiscountStrategy {

    @Override
    public double calculateItemPrice(CartItem item) {
        return ((item.getQuantity()/2) + (item.getQuantity()%2)) * item.getProduct().getPrice();    }
    
}
