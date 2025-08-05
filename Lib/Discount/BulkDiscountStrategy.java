package Lib.Discount;

import Lib.CartItem;

public class BulkDiscountStrategy implements DiscountStrategy{
    private final int minimumQuantity;
    private final double discountPercentage;
    
    public BulkDiscountStrategy(int minimumQuantity , double discountPercentage){
        this.minimumQuantity = minimumQuantity;
        this.discountPercentage = discountPercentage;
    }

    @Override
    public double calculatePrice(CartItem item) {
        double originalPrice = item.getProduct().getPrice(); //ค้นหาราคาเดิมของสินค้า
        if (item.getQuantity() >= minimumQuantity) { //ถ้าจำนวนสินค้ามากกว่าเท่ากับขั้นต่ำของจำวนสินค้าที่ระบุในโค้ด
            return originalPrice * (1.0 - discountPercentage); // ราคาเดิม * 1 - ส่วนลดที่เป็น %
        }
        return originalPrice; //คืนค่าที่คำนวณได้ หรือ ค่าเดิมๆ
    }
 
    
}
