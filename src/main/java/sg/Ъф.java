package sg;

import java.util.function.Predicate;

public abstract class Ъф extends ф9 implements Ж弟 {
   Predicate ARROWS;
   Predicate ARROWS_OR_FIREWORKS;

   public static void ПП() {
      ARROWS = var0 -> var0.getItem().isIn(П_.ARROWS);
      ARROWS_OR_FIREWORKS = ARROWS.or(var0 -> var0.getItem() == оТ.FIREWORK_ROCKET);
   }

   public abstract Predicate getInventoryAmmoPredicate();

   public Predicate getAmmoPredicate() {
      return this.getInventoryAmmoPredicate();
   }

   public static мЕ getHeldAmmo(ск var0, Predicate var1) {
      if (var1.test(var0.getHeldItem(ф.OFF_HAND))) {
         return var0.getHeldItem(ф.OFF_HAND);
      } else {
         return var1.test(var0.getHeldItem(ф.MAIN_HAND)) ? var0.getHeldItem(ф.MAIN_HAND) : мЕ.EMPTY;
      }
   }

   @Override
   public int getItemEnchantability() {
      return 1;
   }

   public Ъф(ф9$西 var1) {
      super(var1);
   }

   public abstract int func_230305_d_();
}
