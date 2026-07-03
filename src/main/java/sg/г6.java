package sg;

import java.util.Random;

public class г6 extends тЛ implements Ж弟, 6ь, Оз, 4l, Ж0 {
   static ъо WATERLOGGED;
   static тФ PICKLES;
   static 9Ы ONE_SHAPE;
   static 9Ы TWO_SHAPE;
   static 9Ы THREE_SHAPE;
   static 9Ы FOUR_SHAPE;
   4ч stateContainer;

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      if (!var1.isValidPosition(var4, var5)) {
         return Рщ.AIR.getDefaultState();
      } else {
         if ((Boolean)var1.get(WATERLOGGED)) {
            var4.getPendingFluidTicks().scheduleTick(var5, яЙ.WATER, яЙ.WATER.getTickRate(var4));
         }

         return super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
      }
   }

   public static boolean isInBadEnvironment(йщ var0) {
      return !(Boolean)var0.get(WATERLOGGED);
   }

   @Override
   protected boolean isValidGround(йщ var1, O0 var2, цМ var3) {
      return !var1.getCollisionShape(var2, var3).project(弟l.UP).isEmpty() || var1.isSolidSide(var2, var3, 弟l.UP);
   }

   @Override
   public void grow(Oм var1, Random var2, цМ var3, йщ var4) {
      if (!isInBadEnvironment(var4) && var1.getBlockState(var3.down()).isIn(Еи.CORAL_BLOCKS)) {
         byte var5 = 5;
         byte var6 = 1;
         byte var7 = 2;
         int var8 = 0;
         int var9 = var3.getX() - 2;
         int var10 = 0;

         for (int var11 = 0; var11 < 5; var11++) {
            for (int var12 = 0; var12 < var6; var12++) {
               int var13 = 2 + var3.getY() - 1;

               for (int var14 = var13 - 2; var14 < var13; var14++) {
                  цМ var15 = new цМ(var9 + var11, var14, var3.getZ() - var10 + var12);
                  if (var15 != var3 && var2.nextInt(6) == 0 && var1.getBlockState(var15).isIn(Рщ.WATER)) {
                     йщ var16 = var1.getBlockState(var15.down());
                     if (var16.isIn(Еи.CORAL_BLOCKS)) {
                        var1.setBlockState(var15, (йщ)Рщ.SEA_PICKLE.getDefaultState().with(PICKLES, Integer.valueOf(var2.nextInt(4) + 1)), 3);
                     }
                  }
               }
            }

            if (var8 < 2) {
               var6 += 2;
               var10++;
            } else {
               var6 -= 2;
               var10--;
            }

            var8++;
         }

         var1.setBlockState(var3, (йщ)var4.with(PICKLES, Integer.valueOf(4)), 2);
      }
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      switch (var1.get(PICKLES)) {
         case 1:
         default:
            return ONE_SHAPE;
         case 2:
            return TWO_SHAPE;
         case 3:
            return THREE_SHAPE;
         case 4:
            return FOUR_SHAPE;
      }
   }

   protected г6(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(PICKLES, Integer.valueOf(1))).with(WATERLOGGED, Boolean.valueOf(true)));
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      йщ var2 = var1.getWorld().getBlockState(var1.getPos());
      if (var2.isIn(this)) {
         return (йщ)var2.with(PICKLES, Integer.valueOf(Math.min(4, (Integer)var2.get(PICKLES) + 1)));
      } else {
         Сй var3 = var1.getWorld().getFluidState(var1.getPos());
         boolean var4 = var3.getFluid() == яЙ.WATER;
         return (йщ)super.getStateForPlacement(var1).with(WATERLOGGED, Boolean.valueOf(var4));
      }
   }

   @Override
   public boolean canGrow(O0 var1, цМ var2, йщ var3, boolean var4) {
      return true;
   }

   @Override
   public boolean isReplaceable(йщ var1, Рм var2) {
      return var2.getItem().getItem() == this.asItem() && var1.get(PICKLES) < 4 ? true : super.isReplaceable(var1, var2);
   }

   @Override
   public Сй getFluidState(йщ var1) {
      return var1.get(WATERLOGGED) ? яЙ.WATER.getStillFluidState(false) : super.getFluidState(var1);
   }

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      цМ var4 = var3.down();
      return this.isValidGround(var2.getBlockState(var4), var2, var4);
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(PICKLES, WATERLOGGED);
   }

   public static void Щл() {
      PICKLES = Бм.PICKLES_1_4;
      WATERLOGGED = Бм.WATERLOGGED;
      ONE_SHAPE = Лм.makeCuboidShape(6.0, 0.0, 6.0, 10.0, 6.0, 10.0);
      TWO_SHAPE = Лм.makeCuboidShape(3.0, 0.0, 3.0, 13.0, 6.0, 13.0);
      THREE_SHAPE = Лм.makeCuboidShape(2.0, 0.0, 2.0, 14.0, 6.0, 14.0);
      FOUR_SHAPE = Лм.makeCuboidShape(2.0, 0.0, 2.0, 14.0, 7.0, 14.0);
   }

   @Override
   public boolean canUseBonemeal(Вг var1, Random var2, цМ var3, йщ var4) {
      return true;
   }

   @Override
   public boolean allowsMovement(йщ var1, O0 var2, цМ var3, Бо var4) {
      return false;
   }
}
