package sg;

import com.google.gson.JsonObject;
import java.util.Collection;
import java.util.Collections;

class п4 implements Ш1 {
   мЕ stack;

   private п4(мЕ var1) {
      this.stack = var1;
   }

   @Override
   public JsonObject serialize() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("item", 2У.ITEM.getKey(this.stack.getItem()).toString());
      return var1;
   }

   @Override
   public Collection getStacks() {
      return Collections.singleton(this.stack);
   }
}
