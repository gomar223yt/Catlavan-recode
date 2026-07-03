package sg;

import java.util.Random;
import java.util.function.Supplier;

public class 3м extends тЛ implements Ж弟, Ж0 {
   9Ы SHAPE;
   Supplier fungusFeature;

   public static void Ьи() {
      SHAPE = Лм.makeCuboidShape(4.0, 0.0, 4.0, 12.0, 9.0, 12.0);
   }

   @Override
   public void grow(Oм var1, Random var2, цМ var3, йщ var4) {
      ((ьу)this.fungusFeature.get()).func_242765_a(var1, var1.getChunkProvider().getChunkGenerator(), var2, var3);
   }

   @Override
   public boolean canUseBonemeal(Вг var1, Random var2, цМ var3, йщ var4) {
      return (double)var2.nextFloat() < 0.4;
   }

   protected _м/* $VF was: 3м*/(щя$ф var1, Supplier var2) {
      super(var1);
      this.fungusFeature = var2;
   }

   @Override
   protected boolean isValidGround(йщ var1, O0 var2, цМ var3) {
      return var1.isIn(Еи.NYLIUM) || var1.isIn(Рщ.MYCELIUM) || var1.isIn(Рщ.SOUL_SOIL) || super.isValidGround(var1, var2, var3);
   }

   @Override
   public boolean canGrow(O0 var1, цМ var2, йщ var3, boolean var4) {
      Лм var5 = ((бы)((ьу)this.fungusFeature.get()).config).field_236303_f_.getBlock();
      Лм var6 = var1.getBlockState(var2.down()).getBlock();
      return var6 == var5;
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return SHAPE;
   }
}
