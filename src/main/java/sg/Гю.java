package sg;

import java.util.Random;

public class Гю extends Лм implements Ж弟, 6ь {
   static ъо DRAG;
   4ч stateContainer;

   public static boolean canHoldBubbleColumn(西Б var0, цМ var1) {
      Сй var2 = var0.getFluidState(var1);
      return var0.getBlockState(var1).isIn(Рщ.WATER) && var2.getLevel() >= 8 && var2.isSource();
   }

   @Override
   public void animateTick(йщ var1, Вг var2, цМ var3, Random var4) {
      double var5 = (double)var3.getX();
      double var7 = (double)var3.getY();
      double var9 = (double)var3.getZ();
      if ((Boolean)var1.get(DRAG)) {
         var2.addOptionalParticle(ъН.CURRENT_DOWN, var5 + 0.5, var7 + 0.8, var9, 0.0, 0.0, 0.0);
         if (var4.nextInt(200) == 0) {
            var2.playSound(
               var5, var7, var9, фы.BLOCK_BUBBLE_COLUMN_WHIRLPOOL_AMBIENT, А衣.BLOCKS, 0.2F + var4.nextFloat() * 0.2F, 0.9F + var4.nextFloat() * 0.15F, false
            );
         }
      } else {
         var2.addOptionalParticle(ъН.BUBBLE_COLUMN_UP, var5 + 0.5, var7, var9 + 0.5, 0.0, 0.04, 0.0);
         var2.addOptionalParticle(
            ъН.BUBBLE_COLUMN_UP, var5 + (double)var4.nextFloat(), var7 + (double)var4.nextFloat(), var9 + (double)var4.nextFloat(), 0.0, 0.04, 0.0
         );
         if (var4.nextInt(200) == 0) {
            var2.playSound(
               var5, var7, var9, фы.BLOCK_BUBBLE_COLUMN_UPWARDS_AMBIENT, А衣.BLOCKS, 0.2F + var4.nextFloat() * 0.2F, 0.9F + var4.nextFloat() * 0.15F, false
            );
         }
      }
   }

   private static boolean getDrag(O0 var0, цМ var1) {
      йщ var2 = var0.getBlockState(var1);
      return var2.isIn(Рщ.BUBBLE_COLUMN) ? (Boolean)var2.get(DRAG) : !var2.isIn(Рщ.SOUL_SAND);
   }

   @Override
   public void onBlockAdded(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      placeBubbleColumn(var2, var3.up(), getDrag(var2, var3.down()));
   }

   @Override
   public Хц pickupFluid(西Б var1, цМ var2, йщ var3) {
      var1.setBlockState(var2, Рщ.AIR.getDefaultState(), 11);
      return яЙ.WATER;
   }

   public Гю(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)((йщ)this.stateContainer.getBaseState()).with(DRAG, Boolean.valueOf(true)));
   }

   public static void placeBubbleColumn(西Б var0, цМ var1, boolean var2) {
      if (canHoldBubbleColumn(var0, var1)) {
         var0.setBlockState(var1, (йщ)Рщ.BUBBLE_COLUMN.getDefaultState().with(DRAG, Boolean.valueOf(var2)), 2);
      }
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      if (!var1.isValidPosition(var4, var5)) {
         return Рщ.WATER.getDefaultState();
      } else {
         if (var2 == 弟l.DOWN) {
            var4.setBlockState(var5, (йщ)Рщ.BUBBLE_COLUMN.getDefaultState().with(DRAG, Boolean.valueOf(getDrag(var4, var6))), 2);
         } else if (var2 == 弟l.UP && !var3.isIn(Рщ.BUBBLE_COLUMN) && canHoldBubbleColumn(var4, var6)) {
            var4.getPendingBlockTicks().scheduleTick(var5, this, 5);
         }

         var4.getPendingFluidTicks().scheduleTick(var5, яЙ.WATER, яЙ.WATER.getTickRate(var4));
         return super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
      }
   }

   @Override
   public void tick(йщ var1, Oм var2, цМ var3, Random var4) {
      placeBubbleColumn(var2, var3.up(), getDrag(var2, var3));
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(DRAG);
   }

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      йщ var4 = var2.getBlockState(var3.down());
      return var4.isIn(Рщ.BUBBLE_COLUMN) || var4.isIn(Рщ.MAGMA_BLOCK) || var4.isIn(Рщ.SOUL_SAND);
   }

   @Override
   public ЪН getRenderType(йщ var1) {
      return ЪН.INVISIBLE;
   }

   public static void ШЦ() {
      DRAG = Бм.DRAG;
   }

   @Override
   public Сй getFluidState(йщ var1) {
      return яЙ.WATER.getStillFluidState(false);
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return OЯ.empty();
   }

   @Override
   public void onEntityCollision(йщ var1, Вг var2, цМ var3, ЪЮ var4) {
      йщ var5 = var2.getBlockState(var3.up());
      if (var5.isAir()) {
         var4.onEnterBubbleColumnWithAirAbove((Boolean)var1.get(DRAG));
         if (!var2.isRemote) {
            Oм var6 = (Oм)var2;

            for (int var7 = 0; var7 < 2; var7++) {
               var6.spawnParticle(
                  ъН.SPLASH,
                  (double)var3.getX() + var2.rand.nextDouble(),
                  (double)(var3.getY() + 1),
                  (double)var3.getZ() + var2.rand.nextDouble(),
                  1,
                  0.0,
                  0.0,
                  0.0,
                  1.0
               );
               var6.spawnParticle(
                  ъН.BUBBLE,
                  (double)var3.getX() + var2.rand.nextDouble(),
                  (double)(var3.getY() + 1),
                  (double)var3.getZ() + var2.rand.nextDouble(),
                  1,
                  0.0,
                  0.01,
                  0.0,
                  0.2
               );
            }
         }
      } else {
         var4.onEnterBubbleColumn((Boolean)var1.get(DRAG));
      }
   }
}
