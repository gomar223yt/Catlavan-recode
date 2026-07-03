package sg;

import com.google.gson.JsonObject;
import java.util.Collection;

public class з衣 extends г implements Щм {
   static до ID;

   @Override
   public до getId() {
      return ID;
   }

   public void trigger(ГЕ var1, мЕ var2, ЭI var3, Collection var4) {
      9O var5 = иЩ.getLootContext(var1, (ЪЮ)(var3.func_234607_k_() != null ? var3.func_234607_k_() : var3));
      this.triggerListeners(var1, var3x -> var3x.test(var2, var5, var4));
   }

   public ТЭ deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      Ют var4 = Ют.deserialize(var1.get("rod"));
      дН var5 = дН.deserializeJSONObject(var1, "entity", var3);
      Ют var6 = Ют.deserialize(var1.get("item"));
      return new ТЭ(var2, var4, var5, var6);
   }

   public static void УЗ() {
      ID = new до("fishing_rod_hooked");
   }
}
