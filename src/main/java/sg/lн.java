package sg;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.Optional;
import java.util.function.Consumer;

class lн extends д4 implements Consumer {
   String valueToMatch;

   @Override
   public JsonElement toJsonElement() {
      return new JsonPrimitive(this.valueToMatch);
   }

   @Override
   protected boolean matchesExact(必Э var1, ЩФ var2) {
      Comparable var3 = var1.get(var2);
      Optional var4 = var2.parseValue(this.valueToMatch);
      return var4.isPresent() && var3.compareTo((Comparable)var4.get()) == 0;
   }

   public lн(String var1, String var2) {
      super(var1);
      this.valueToMatch = var2;
   }
}
