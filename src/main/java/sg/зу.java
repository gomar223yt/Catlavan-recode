package sg;

import com.google.common.collect.ImmutableSet;
import java.util.Set;
import java.util.function.Predicate;
import sg._Ъ.西;

public class зу implements Predicate, щй, _Ъ {
   жЭ enchantment;
   float[] chances;

   public 2А func_230419_b_() {
      return АТ.TABLE_BONUS;
   }

   public boolean test(9O var1) {
      мЕ var2 = (мЕ)var1.get(西т.TOOL);
      int var3 = var2 != null ? ЯО.getEnchantmentLevel(this.enchantment, var2) : 0;
      float var4 = this.chances[Math.min(var3, this.chances.length - 1)];
      return var1.getRandom().nextFloat() < var4;
   }

   private зу(жЭ var1, float[] var2) {
      this.enchantment = var1;
      this.chances = var2;
   }

   public static 西 builder(жЭ var0, float... var1) {
      return () -> new зу(var0, var1);
   }

   @Override
   public Set getRequiredParameters() {
      return ImmutableSet.of(西т.TOOL);
   }
}
