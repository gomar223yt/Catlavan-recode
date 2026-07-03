package sg;

import com.google.gson.JsonArray;
import java.util.function.Consumer;
import java.util.function.Function;

public class еъ$西 implements еъ$Л {
   до identifier;

   @Override
   public boolean matches(Function var1, Function var2, Consumer var3) {
      Object var4 = var2.apply(this.identifier);
      if (var4 == null) {
         return false;
      } else {
         var3.accept(var4);
         return true;
      }
   }

   @Override
   public void addAdditionalData(JsonArray var1) {
      var1.add(this.identifier.toString());
   }

   @Override
   public String toString() {
      return this.identifier.toString();
   }

   public еъ$西(до var1) {
      this.identifier = var1;
   }
}
