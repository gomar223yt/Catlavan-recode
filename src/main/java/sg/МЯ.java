package sg;

import java.util.function.Predicate;

public class МЯ implements 弟н {
   boolean sneaking;
   double posY;
   ф9 item;
   Predicate fluidPredicate;
   弟н DUMMY;

   @Override
   public boolean getPosY() {
      return this.sneaking;
   }

   protected МЯ(boolean var1, double var2, ф9 var4, Predicate var5) {
      this.sneaking = var1;
      this.posY = var2;
      this.item = var4;
      this.fluidPredicate = var5;
   }

   @Override
   public boolean func_230426_a_(Сй var1, пю var2) {
      return this.fluidPredicate.test(var2) && !var1.getFluid().isEquivalentTo(var2);
   }

   @Override
   public boolean func_216378_a(9Ы var1, цМ var2, boolean var3) {
      return this.posY > (double)var2.getY() + var1.getEnd(弟l$ы.Y) - 1.0E-5F;
   }

   @Override
   public boolean hasItem(ф9 var1) {
      return this.item == var1;
   }

   public static void жжЫ() {
      DUMMY = new Тш(false, -Double.MAX_VALUE, оТ.AIR, var0 -> false);
   }

   protected МЯ(ЪЮ var1) {
      this(
         var1.isDescending(),
         var1.getPosY(),
         var1 instanceof ск ? ((ск)var1).getHeldItemMainhand().getItem() : оТ.AIR,
         var1 instanceof ск ? ((ск)var1)::func_230285_a_ : var0 -> false
      );
   }
}
