package sg;

import java.util.Optional;
import java.util.function.BiFunction;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class уХ extends Кя implements BiFunction, щй, Р西 {
   Logger LOGGER;

   @Override
   public ъш getFunctionType() {
      return Жй.FURNACE_SMELT;
   }

   public мЕ doApply(мЕ var1, 9O var2) {
      if (var1.isEmpty()) {
         return var1;
      } else {
         Optional var3 = var2.getWorld().getRecipeManager().getRecipe(lГ.SMELTING, new ыO(var1), var2.getWorld());
         if (var3.isPresent()) {
            мЕ var4 = ((Жю)var3.get()).getRecipeOutput();
            if (!var4.isEmpty()) {
               мЕ var5 = var4.copy();
               var5.setCount(var1.getCount());
               return var5;
            }
         }

         LOGGER.warn("Couldn't smelt {} because there is no smelting recipe", var1);
         return var1;
      }
   }

   public static void ъжЮ() {
      LOGGER = LogManager.getLogger();
   }

   private уХ(_Ъ[] var1) {
      super(var1);
   }

   public static ии func_215953_b() {
      return builder(уХ::new);
   }
}
