package Lib;
/**
 * ADT ที่ไม่มีการเปลี่ยนรูป (Immutable) สำหรับการจัดเก็บข้อมูลสินค้า
 * คลาส Product เป็น final เพื่อป้องกันการสืบทอด และ รับประกัน Immutability หรือ การล็อกข้อมูลไม่ให้มีการเปลี่ยนค่าภายหลัง
 */
public final class Product {
    private final String ProductID ;
    private final String ProductName ;
    private final double Price ;

    // Rep Invariant (RI) : เงื่อนไขข้อมูลที่ต้องเป็นจริงเสมอ
    //  - ProductID and ProductName are not null or blank , ProductID และ ProductName จะต้องไม่ว่างเปล่า
    //  - Price >= 0 , Price จะต้องมากกว่าเท่ากับ 0
    // 
    // Abstracttion Function (AF) : 
    //  - AF(ProductID , ProductName , Price) = A product with the ProductID , ProductName and Price.

    /**
     * ตรวจสอบ Rep Invariant ว่าเป็นจริงหรือไม่
     */
    private void checkRep(){
        if (ProductID == null || ProductID.isBlank()) {
            throw new RuntimeException("RI violated : ProductID is null");
        }
        if (ProductName == null || ProductName.isBlank()) {
            throw new RuntimeException("RI violated : ProductName is null");
        }
        if (Price < 0) {
            throw new RuntimeException("RI violated : Price is less than 0");
        }
    }

    /**
     * สร้างอ็อปเจ็กของ Product
     * @param ProductID = รหัสสินค้า (ต้องไม่เป็นค่าว่าง)
     * @param ProductName = ชื่อสินค้า (ต้องไม่เป็นค่าว่าง)
     * @param Price = ราคาสินค้า (ต้องไม่ติดลบ)
     */
    public Product(String ProductID , String ProductName , double Price){
        this.ProductID = ProductID;
        this.ProductName = ProductName;
        this.Price = Price;
        checkRep();
    }

    public String getProductID(){ return ProductID; }

    public String getProductName(){ return ProductName; }

    public double getPrice(){ return Price; }


    /**
     * เปรียบเทียบ Product 2 ชิ้นด้วย ProductID
     * @param obj 
     * @return true เมื่อ ID เหมือนกัน
     */
    public boolean equals(Object obj){
        if(this == obj) { return true ;}
        if (obj == null || getClass() != obj.getClass()) { return false ;}
        Product product = (Product) obj ;
        return ProductID.equals(product.ProductID);
    }
}