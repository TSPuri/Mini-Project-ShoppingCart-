package Lib;

public class CartItem {
    
    private final Product product;
    private int quantity;

    private void checkRep(){
        if(product.getProductName() == null){
            throw new RuntimeException("ค่า prosuct เป็น null");
        }
        if(quantity < 0){
            throw new RuntimeException("ค่า quantity ติดลบ");
        }
    
    }
    public CartItem(Product product,int quantity){
        this.product = product;
        this.quantity = quantity;
        checkRep();
    }

    public void increaseQuantity(int amount){

        if(amount > 0){
            this.quantity += amount;
        }
        checkRep();
    }
    public Product getProduct(){
        return this.product;
    }
    public int getQuantity(){
        return this.quantity;
    }

}
