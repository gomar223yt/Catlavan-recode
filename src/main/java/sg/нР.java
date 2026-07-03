package sg;

import com.google.common.collect.ImmutableSet;
import java.util.Set;
import java.util.function.BiFunction;

public class нР extends Кя implements BiFunction, щй, Р西 {
   яЭ source;

   private нР(_Ъ[] var1, яЭ var2) {
      super(var1);
      this.source = var2;
   }

   public мЕ doApply(мЕ var1, 9O var2) {
      Object var3 = var2.get(this.source.parameter);
      if (var3 instanceof Ащ) {
         Ащ var4 = (Ащ)var3;
         if (var4.hasCustomName()) {
            var1.setDisplayName(var4.getDisplayName());
         }
      }

      return var1;
   }

   @Override
   public Set getRequiredParameters() {
      return ImmutableSet.of(this.source.parameter);
   }

   public static ии builder(яЭ var0) {
      return builder(var1 -> new нР(var1, var0));
   }

   @Override
   public ъш getFunctionType() {
      return Жй.COPY_NAME;
   }
}
