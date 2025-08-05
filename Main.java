import Lib.*;


public class Main {
    public static void main(String[] args) {
       Product a = new Product("P001", "Fish", 35) ;
       Product b = new Product("P002", "Water", 10) ;

       ProductCatalog catalog = new ProductCatalog();
       catalog.addProduct(a);
       catalog.addProduct(b);
       catalog.addProduct(a);

       CartItem item1 = new CartItem(catalog.FindByID("P001"), 2);
       CartItem item2 = new CartItem(b, 3);
    }
}
