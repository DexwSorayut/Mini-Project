package Lib;

import java.util.ArrayList;

public class ProductCatalog {
    private final ArrayList<Product> products = new ArrayList<>();

    // Rep Invariant (RI) : เงื่อนไขข้อมูลที่ต้องเป็นจริงเสมอ
    //  - products are not null and not same product in array , product จะต้องไม่ว่างเปล่า และ ไม่มีสินค้าซ้ำกัน
    // 
    // Abstracttion Function (AF) : 
    //  - AF(products) =  A catalog of all available product.

    public void checkRep(){
        if (products == null) {
            throw new RuntimeException("RI violated : product is null");
        }
        // ตรวจหาค่าซ้ำ
        for(int i = 0; i < products.size();i++){
            for(int j = i+1;j < products.size();j++){
                if(products.get(i).equals(products.get(j))){
                    throw new RuntimeException("RI violated : product is same some product");
                }
            }
        }
    }

    public ProductCatalog(){
        checkRep();
    }

    /**
     * เพิ่มสินค้าเข้า Catalog
     * @param product = สินค้าที่ต้องการเพิ่ม
     */
    public void addProduct(Product product){
        if (product != null && !products.contains(product)) {
            products.add(product);
        }
        checkRep();
    }

    /**
     * ค้นหาสินค้าจากรหัสสินค้า
     * @param ProductID = รหัสสินค้าที่ต้องการหา
     * @return Object Project ถ้าหากค้นเจอ , null ถ้าหากค้นไม่เจอ
     */
    public Product FindByID(String ProductID){
        for (Product p : products) {
            if (p.getProductID().equals(ProductID) ) {
                return p ;
            }
        }
        return null;
    }

}
