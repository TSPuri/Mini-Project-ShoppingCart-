package Lib;



public class Product {
    private final String productId;
    private final String productName;
    private final double price;


    private void checkRep(){
        if(productName == null || productName.isBlank()){

            throw new RuntimeException("เป็นค่า null or Blank");
        }
        if(productId == null || productId.isBlank()){
            throw new RuntimeException("ค่าเป็น null or Blank");
        }
        if(price < 0){
            throw new RuntimeException("ค่าติดลบ");
        }
    
    }

    public Product(String productName,String productId,double price){
        this.productName = productName;
        this.productId = productId;
        this.price = price;
        checkRep();
    }
    public String getProductName(){
        return this.productName;
    }
    public String getProductId(){
        return this.productId;
    }
    public double getPrice(){
        return this.price;
    }


}
