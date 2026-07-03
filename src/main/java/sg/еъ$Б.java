package sg;

import com.google.gson.JsonArray;
import java.util.function.Consumer;
import java.util.function.Function;

public class еъ$Б implements еъ$Л {
   до id;

   @Override
   public String toString() {
      return "#" + this.id;
   }

   @Override
   public void addAdditionalData(JsonArray var1) {
      var1.add("#" + this.id);
   }

   @Override
   public boolean matches(Function var1, Function var2, Consumer var3) {
      еъ var4 = (еъ)var1.apply(this.id);
      if (var4 == null) {
         return false;
      } else {
         var4.getAllElements().forEach(var3);
         return true;
      }
   }

   public еъ$Б(до var1) {
      this.id = var1;
   }
}
