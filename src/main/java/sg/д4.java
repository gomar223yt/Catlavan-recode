package sg;

import com.google.gson.JsonElement;
import java.util.function.Consumer;

abstract class д4 implements Consumer {
   String propertyName;

   public String getPropertyName() {
      return this.propertyName;
   }

   public д4(String var1) {
      this.propertyName = var1;
   }

   public abstract JsonElement toJsonElement();

   public void runIfNotPresent(4ч var1, Consumer var2) {
      ЩФ var3 = var1.getProperty(this.propertyName);
      if (var3 == null) {
         var2.accept(this.propertyName);
      }
   }

   protected abstract boolean matchesExact(必Э var1, ЩФ var2);

   public boolean test(4ч var1, 必Э var2) {
      ЩФ var3 = var1.getProperty(this.propertyName);
      return var3 == null ? false : this.matchesExact(var2, var3);
   }
}
