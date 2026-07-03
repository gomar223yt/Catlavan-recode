package sg;

import java.util.function.BiFunction;

public class щф extends Кя implements BiFunction, щй, Р西 {
   ь5 countRange;

   private щф(_Ъ[] var1, ь5 var2) {
      super(var1);
      this.countRange = var2;
   }

   public static ии builder(ь5 var0) {
      return builder(var1 -> new щф(var1, var0));
   }

   public мЕ doApply(мЕ var1, 9O var2) {
      var1.setCount(this.countRange.generateInt(var2.getRandom()));
      return var1;
   }

   @Override
   public ъш getFunctionType() {
      return Жй.SET_COUNT;
   }
}
