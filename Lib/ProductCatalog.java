package Lib;

import java.util.ArrayList;

public class ProductCatalog {
    private final ArrayList<Product> products = new ArrayList<>();

    private void checkRep(){
        if(products == null){
            throw new RuntimeException("product มีค่าเป็น null");
        }
        for (int i = 0; i < products.size(); i++) {
            for (int j = i + 1; j < products.size(); j++) {
                if(products.get(i).getProductId().equals(products.get(j).getProductId()));
            }
        }
    }
    public ProductCatalog(){
        checkRep();
    }
    public void addProduct(Product product){

        if(product != null && !products.contains(product)){
            products.add(product);
            checkRep();
        }
    }
    public Product findById(String productId){

        for(Product p : products){
            if(p.getProductId().equals(productId)){
                return p;
            }
            
        }
    
        return null;
    }


}
