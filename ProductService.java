// Source code is decompiled from a .class file using FernFlower decompiler.
import java.util.Iterator;
import java.util.List;

public class ProductService {
   private final String FILE = "products.ser";
   private List<Product> products = FileUtil.loadList("products.ser");

   public ProductService() {
   }

   public List<Product> getAllProducts() {
      return this.products;
   }

   public Product getById(String var1) {
      if (var1 == null) {
         return null;
      } else {
         Iterator var2 = this.products.iterator();

         Product var3;
         do {
            if (!var2.hasNext()) {
               return null;
            }

            var3 = (Product)var2.next();
         } while(!var3.getId().equals(var1));

         return var3;
      }
   }

   public void addProduct(Product var1) {
      if (this.getById(var1.getId()) != null) {
         throw new IllegalArgumentException("Product ID already exists: " + var1.getId());
      } else {
         this.products.add(var1);
         this.save();
      }
   }

   public void updateProduct(Product var1) {
      for(int var2 = 0; var2 < this.products.size(); ++var2) {
         if (((Product)this.products.get(var2)).getId().equals(var1.getId())) {
            this.products.set(var2, var1);
            this.save();
            return;
         }
      }

      throw new IllegalArgumentException("Product not found: " + var1.getId());
   }

   public void deleteProduct(String var1) {
      this.products.removeIf((var1x) -> {
         return var1x.getId().equals(var1);
      });
      this.save();
   }

   private void save() {
      FileUtil.saveList("products.ser", this.products);
   }
}
