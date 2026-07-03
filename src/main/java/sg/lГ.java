package sg;

import java.util.Optional;
import java.util.function.Supplier;

public interface lГ extends Supplier {
   lГ CRAFTING;
   lГ SMELTING;
   lГ BLASTING;
   lГ SMOKING;
   lГ CAMPFIRE_COOKING;
   lГ STONECUTTING;
   lГ SMITHING;

   static lГ register(String var0) {
      return (lГ)2У.register(2У.RECIPE_TYPE, new до(var0), new lГ$西(var0));
   }

   default Optional matches(иЙ var1, Вг var2, ЬЕ var3) {
      return var1.matches(var3, var2) ? Optional.of(var1) : Optional.empty();
   }

   static void 衣д() {
      CRAFTING = register("crafting");
      SMELTING = register("smelting");
      BLASTING = register("blasting");
      SMOKING = register("smoking");
      CAMPFIRE_COOKING = register("campfire_cooking");
      STONECUTTING = register("stonecutting");
      SMITHING = register("smithing");
   }
}
