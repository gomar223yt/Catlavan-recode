package sg;

public class ъ弟 extends Юх implements Ж弟, Оз {
   ЦА HALF;
   9Ы SHAPE;

   public ъ弟(щя$ф var1) {
      super(var1);
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      йщ var2 = super.getStateForPlacement(var1);
      if (var2 != null) {
         Сй var3 = var1.getWorld().getFluidState(var1.getPos().up());
         if (var3.isTagged(оI.WATER) && var3.getLevel() == 8) {
            return var2;
         }
      }

      return null;
   }

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      if (var1.get(HALF) == Ч_.UPPER) {
         йщ var5 = var2.getBlockState(var3.down());
         return var5.isIn(this) && var5.get(HALF) == Ч_.LOWER;
      } else {
         Сй var4 = var2.getFluidState(var3);
         return super.isValidPosition(var1, var2, var3) && var4.isTagged(оI.WATER) && var4.getLevel() == 8;
      }
   }

   @Override
   public boolean canContainFluid(O0 var1, цМ var2, йщ var3, Хц var4) {
      return false;
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return SHAPE;
   }

   public static void Вэ() {
      HALF = Юх.HALF;
      SHAPE = Лм.makeCuboidShape(2.0, 0.0, 2.0, 14.0, 16.0, 14.0);
   }

   @Override
   protected boolean isValidGround(йщ var1, O0 var2, цМ var3) {
      return var1.isSolidSide(var2, var3, 弟l.UP) && !var1.isIn(Рщ.MAGMA_BLOCK);
   }

   @Override
   public Сй getFluidState(йщ var1) {
      return яЙ.WATER.getStillFluidState(false);
   }

   @Override
   public boolean receiveFluid(西Б var1, цМ var2, йщ var3, Сй var4) {
      return false;
   }

   @Override
   public мЕ getItem(O0 var1, цМ var2, йщ var3) {
      return new мЕ(Рщ.SEAGRASS);
   }
}
