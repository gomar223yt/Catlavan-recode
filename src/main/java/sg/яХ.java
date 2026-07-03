package sg;

import com.google.common.collect.ImmutableSet;
import java.util.Set;
import java.util.function.BiFunction;

public class яХ extends Кя implements BiFunction, щй, Р西 {
   _С count;
   int limit;

   private яХ(_Ъ[] var1, _С var2, int var3) {
      super(var1);
      this.count = var2;
      this.limit = var3;
   }

   public мЕ doApply(мЕ var1, 9O var2) {
      ЪЮ var3 = (ЪЮ)var2.get(西т.KILLER_ENTITY);
      if (var3 instanceof ск) {
         int var4 = ЯО.getLootingModifier((ск)var3);
         if (var4 == 0) {
            return var1;
         }

         float var5 = (float)var4 * this.count.generateFloat(var2.getRandom());
         var1.grow(Math.round(var5));
         if (this.func_215917_b() && var1.getCount() > this.limit) {
            var1.setCount(this.limit);
         }
      }

      return var1;
   }

   private boolean func_215917_b() {
      return this.limit > 0;
   }

   @Override
   public ъш getFunctionType() {
      return Жй.LOOTING_ENCHANT;
   }

   @Override
   public Set getRequiredParameters() {
      return ImmutableSet.of(西т.KILLER_ENTITY);
   }

   public static Кl builder(_С var0) {
      return new Кl(var0);
   }
}
