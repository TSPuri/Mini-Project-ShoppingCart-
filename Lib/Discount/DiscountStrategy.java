package Lib.Discount;

import Lib.*;

public interface DiscountStrategy {

    double calculateItemPrice(CartItem item);
} 