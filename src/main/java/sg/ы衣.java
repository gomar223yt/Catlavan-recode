package sg;

import java.util.Random;
import java.util.function.BiFunction;

public class ы衣 extends Кя implements BiFunction, щй, Р西 {
   ь5 randomLevel;
   boolean isTreasure;

   public мЕ doApply(мЕ var1, 9O var2) {
      Random var3 = var2.getRandom();
      return ЯО.addRandomEnchantment(var3, var1, this.randomLevel.generateInt(var3), this.isTreasure);
   }

   private ы衣(_Ъ[] var1, ь5 var2, boolean var3) {
      super(var1);
      this.randomLevel = var2;
      this.isTreasure = var3;
   }

   public static ЦI func_215895_a(ь5 var0) {
      return new ЦI(var0);
   }

   @Override
   public ъш getFunctionType() {
      return Жй.ENCHANT_WITH_LEVELS;
   }
}
