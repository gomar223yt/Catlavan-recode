package sg;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;

public class _в extends г implements Щм {
   static до ID;

   @Override
   public до getId() {
      return ID;
   }

   public МЦ deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      дН[] var4 = дН.deserialize(var1, "victims", var3);
      еу var5 = еу.fromJson(var1.get("unique_entity_types"));
      return new МЦ(var2, var4, var5);
   }

   public void test(ГЕ var1, Collection var2) {
      ArrayList var3 = Lists.newArrayList();
      HashSet var4 = Sets.newHashSet();

      for (ЪЮ var6 : var2) {
         var4.add(var6.getType());
         var3.add(иЩ.getLootContext(var1, var6));
      }

      this.triggerListeners(var1, var2x -> var2x.test(var3, var4.size()));
   }

   public static void кЩ() {
      ID = new до("killed_by_crossbow");
   }
}
