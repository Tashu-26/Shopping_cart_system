// Source code is decompiled from a .class file using FernFlower decompiler.
import java.util.Iterator;
import java.util.List;

public class OrderService {
   private final String FILE = "orders.ser";
   private List<Order> orders = FileUtil.loadList("orders.ser");

   public OrderService() {
   }

   public List<Order> getAllOrders() {
      return this.orders;
   }

   public Order getById(String var1) {
      if (var1 == null) {
         return null;
      } else {
         Iterator var2 = this.orders.iterator();

         Order var3;
         do {
            if (!var2.hasNext()) {
               return null;
            }

            var3 = (Order)var2.next();
         } while(!var3.getId().equals(var1));

         return var3;
      }
   }

   public void addOrder(Order var1, ProductService var2, CustomerService var3) {
      if (this.getById(var1.getId()) != null) {
         throw new IllegalArgumentException("Order ID already exists: " + var1.getId());
      } else if (var3.getById(var1.getCustomerId()) == null) {
         throw new IllegalArgumentException("Customer not found: " + var1.getCustomerId());
      } else {
         Product var4 = var2.getById(var1.getProductId());
         if (var4 == null) {
            throw new IllegalArgumentException("Product not found: " + var1.getProductId());
         } else if (var4.getQuantity() < var1.getQuantity()) {
            throw new IllegalStateException("Not enough stock. Available: " + var4.getQuantity());
         } else {
            double var5 = var4.getPrice() * (double)var1.getQuantity();
            var1.setTotalPrice(var5);
            this.orders.add(var1);
            this.save();
            var4.setQuantity(var4.getQuantity() - var1.getQuantity());
            var2.updateProduct(var4);
         }
      }
   }

   public void deleteOrder(String var1) {
      this.orders.removeIf((var1x) -> {
         return var1x.getId().equals(var1);
      });
      this.save();
   }

   private void save() {
      FileUtil.saveList("orders.ser", this.orders);
   }
}
 