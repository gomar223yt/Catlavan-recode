package sg;

import com.google.gson.JsonObject;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class пO extends г implements Щм {
   static до ID;

   public lй deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      дН[] var4 = дН.deserialize(var1, "victims", var3);
      return new lй(var2, var4);
   }

   public void trigger(ГЕ var1, Collection var2) {
      List var3 = var2.stream().map(var1x -> иЩ.getLootContext(var1, var1x)).collect(Collectors.toList());
      this.triggerListeners(var1, var1x -> var1x.test(var3));
   }

   public static void _1/* $VF was: 41*/() {
      ID = new до("channeled_lightning");
   }

   @Override
   public до getId() {
      return ID;
   }
}
