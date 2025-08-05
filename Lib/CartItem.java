package Lib;
/**
 * ADT ที่สามารถเปลี่ยนค่าได้ (Mutable) สำหรับการจัดเก็บข้อมูลสินค้า 1 รายการในตะกร้า
 */
public class CartItem {
    private final Product product ;
    private int quantity ;

    // Rep Invariant (RI) : เงื่อนไขข้อมูลที่ต้องเป็นจริงเสมอ
    //  - product are not null , product จะต้องไม่ว่างเปล่า
    //  - quantity > 0 , quantity จะต้องมากกว่า 0
    // 
    // Abstracttion Function (AF) : 
    //  - AF(product , quantity) = An item in a shopping cart for the given product with specified quantity.

    private void checkRep(){
        if(product == null){
            throw new RuntimeException("RI violated : product is null");
        }
        if (quantity <= 0) {
            throw new RuntimeException("RI violated : quantity is less than 1");
        }
    }

    /**
     * สร้างรายการสินค้าในตะกร้า
     * @param product = Object ของสินค้า
     * @param quantity = จำนวนสินค้า (ต้องมากกว่า 0)
     */
    public CartItem(Product product , int quantity){
        this.product = product;
        this.quantity = quantity;
        checkRep();
    }

    /**
     * @return Object product
     */
    public Product getProduct(){ return product ; }

    public int getQuantity(){ return quantity ; }

    /**
     * เพิ่มจำนวนสินค้าในรายการสินค้า
     * @param amount = จำนวนที่ต้องการเพิ่ม (ต้องมีค่ามากกว่า 0)
     */
    public void IncreaseQuantity(int amount){
        if (amount > 0) { this.quantity += amount ; }
        checkRep();
    }
}
