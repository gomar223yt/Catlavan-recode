package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;
import java.util.function.BiFunction;

public class Шх extends Кя implements BiFunction, щй, Р西 {
   Map field_215950_a;

   public static СИ func_215948_b() {
      return new СИ();
   }

   public мЕ doApply(мЕ var1, 9O var2) {
      if (var1.getItem() == оТ.SUSPICIOUS_STEW && !this.field_215950_a.isEmpty()) {
         Random var3 = var2.getRandom();
         int var4 = var3.nextInt(this.field_215950_a.size());
         Entry var5 = (Entry)Iterables.get(this.field_215950_a.entrySet(), var4);
         lЭ var6 = (lЭ)var5.getKey();
         int var7 = ((_С)var5.getValue()).generateInt(var3);
         if (!var6.isInstant()) {
            var7 *= 20;
         }

         8l.addEffect(var1, var6, var7);
         return var1;
      } else {
         return var1;
      }
   }

   @Override
   public ъш getFunctionType() {
      return Жй.SET_STEW_EFFECT;
   }

   private Шх(_Ъ[] var1, Map var2) {
      super(var1);
      this.field_215950_a = ImmutableMap.copyOf(var2);
   }
}
