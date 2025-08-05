package Lib;

import java.util.ArrayList;

import Lib.Discount.DefaultPricingStrategy;
import Lib.Discount.DiscountStrategy;

public class PricingService {
    private record StrategyRule(String sku , DiscountStrategy strategy) { }
    private final ArrayList<StrategyRule> strategies = new ArrayList<>();
    private final DiscountStrategy defefaulStrategy = new DefaultPricingStrategy();

    /**
     * ลงทะเบียนส่วนลดสำหรับสินค้า sku ที่กำหนด
     * หากมีโปรโมชั่นสำหรับ sku นี้อยู่แล้ว ให้แทนที่ด้วย sku ตัวใหม่
     * @param sku รหัสสินค้าที่ต้องการนำมาผูกกับโปรโมชั่น
     * @param strategy ส่วนลดที่จะนำมาใช้
     */
    public void addStrategy(String sku , DiscountStrategy strategy){
        StrategyRule ruleToRemove = null;
        for (StrategyRule rule : strategies) {
            if(rule.sku().equals(sku)) {
                ruleToRemove = rule;
                break ;
            }
        }
        if (ruleToRemove != null) {
            strategies.remove(ruleToRemove);
        }
        strategies.add(new StrategyRule(sku, strategy));
    }

    /**
     * คำนวณราคาสินค้า 1 รายการโดยให้ส่วนลดให้เหมาะสมที่สุด
     * @param item รายการสินค้าที่ต้องการคำนวณ
     * @return ราคาที่หักส่วนลดแล้ว
     */
    public double calculateItemPrice(CartItem item){
        String sku = item.getProduct().getProductID();
        for (StrategyRule rule : strategies) {
            if(rule.sku().equals(sku)){
                return rule.strategy.calculatePrice(item);
            }
        }
        return defefaulStrategy.calculatePrice(item);
    }
}
