package Lib.Discount;

import Lib.CartItem;

public class BulkDiscountStrategy implements DiscountStrategy{

    private final int minimumQuantity;
    private final double discountPercentage;
    

    public BulkDiscountStrategy(int minimumQuantity,double discountPercentage){
        this.discountPercentage = discountPercentage;
        this.minimumQuantity = minimumQuantity;
    }
    @Override
    public double calculateItemPrice(CartItem item) {
         double originalPrice = item.getProduct().getPrice() * item.getQuantity();
         if(item.getQuantity() >= minimumQuantity){
            return originalPrice * (1-discountPercentage);
         }
    
         return originalPrice;
        }
    
}
