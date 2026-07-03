package sg;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;

public abstract class г implements Щм {
   Map triggerListeners = Maps.newIdentityHashMap();

   @Override
   public final void removeAllListeners(йл var1) {
      this.triggerListeners.remove(var1);
   }

   protected abstract эз deserializeTrigger(JsonObject var1, дН var2, 5м var3);

   @Override
   public final void addListener(йл var1, тХ var2) {
      this.triggerListeners.computeIfAbsent(var1, var0 -> Sets.newHashSet()).add(var2);
   }

   public final эз deserialize(JsonObject var1, 5м var2) {
      дН var3 = дН.deserializeJSONObject(var1, "player", var2);
      return this.deserializeTrigger(var1, var3, var2);
   }

   @Override
   public final void removeListener(йл var1, тХ var2) {
      Set var3 = (Set)this.triggerListeners.get(var1);
      if (var3 != null) {
         var3.remove(var2);
         if (var3.isEmpty()) {
            this.triggerListeners.remove(var1);
         }
      }
   }

   protected void triggerListeners(ГЕ var1, Predicate var2) {
      йл var3 = var1.getAdvancements();
      Set var4 = (Set)this.triggerListeners.get(var3);
      if (var4 != null && !var4.isEmpty()) {
         9O var5 = иЩ.getLootContext(var1, var1);
         ArrayList var6 = null;

         for (тХ var8 : var4) {
            эз var9 = (эз)var8.getCriterionInstance();
            if (var9.getPlayerCondition().testContext(var5) && var2.test(var9)) {
               if (var6 == null) {
                  var6 = Lists.newArrayList();
               }

               var6.add(var8);
            }
         }

         if (var6 != null) {
            for (тХ var11 : var6) {
               var11.grantCriterion(var3);
            }
         }
      }
   }
}
