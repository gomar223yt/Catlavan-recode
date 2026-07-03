package sg;

import java.util.Optional;
import java.util.Random;

public abstract class ТК extends Лм implements Ж弟 {
   static 9Ы shapeDown;
   float fireDamage;

   @Override
   public void animateTick(йщ var1, Вг var2, цМ var3, Random var4) {
      if (var4.nextInt(24) == 0) {
         var2.playSound(
            (double)var3.getX() + 0.5,
            (double)var3.getY() + 0.5,
            (double)var3.getZ() + 0.5,
            фы.BLOCK_FIRE_AMBIENT,
            А衣.BLOCKS,
            1.0F + var4.nextFloat(),
            var4.nextFloat() * 0.7F + 0.3F,
            false
         );
      }

      цМ var5 = var3.down();
      йщ var6 = var2.getBlockState(var5);
      if (!this.canBurn(var6) && !var6.isSolidSide(var2, var5, 弟l.UP)) {
         if (this.canBurn(var2.getBlockState(var3.west()))) {
            for (int var14 = 0; var14 < 2; var14++) {
               double var19 = (double)var3.getX() + var4.nextDouble() * 0.1F;
               double var24 = (double)var3.getY() + var4.nextDouble();
               double var29 = (double)var3.getZ() + var4.nextDouble();
               var2.addParticle(ъН.LARGE_SMOKE, var19, var24, var29, 0.0, 0.0, 0.0);
            }
         }

         if (this.canBurn(var2.getBlockState(var3.east()))) {
            for (int var15 = 0; var15 < 2; var15++) {
               double var20 = (double)(var3.getX() + 1) - var4.nextDouble() * 0.1F;
               double var25 = (double)var3.getY() + var4.nextDouble();
               double var30 = (double)var3.getZ() + var4.nextDouble();
               var2.addParticle(ъН.LARGE_SMOKE, var20, var25, var30, 0.0, 0.0, 0.0);
            }
         }

         if (this.canBurn(var2.getBlockState(var3.north()))) {
            for (int var16 = 0; var16 < 2; var16++) {
               double var21 = (double)var3.getX() + var4.nextDouble();
               double var26 = (double)var3.getY() + var4.nextDouble();
               double var31 = (double)var3.getZ() + var4.nextDouble() * 0.1F;
               var2.addParticle(ъН.LARGE_SMOKE, var21, var26, var31, 0.0, 0.0, 0.0);
            }
         }

         if (this.canBurn(var2.getBlockState(var3.south()))) {
            for (int var17 = 0; var17 < 2; var17++) {
               double var22 = (double)var3.getX() + var4.nextDouble();
               double var27 = (double)var3.getY() + var4.nextDouble();
               double var32 = (double)(var3.getZ() + 1) - var4.nextDouble() * 0.1F;
               var2.addParticle(ъН.LARGE_SMOKE, var22, var27, var32, 0.0, 0.0, 0.0);
            }
         }

         if (this.canBurn(var2.getBlockState(var3.up()))) {
            for (int var18 = 0; var18 < 2; var18++) {
               double var23 = (double)var3.getX() + var4.nextDouble();
               double var28 = (double)(var3.getY() + 1) - var4.nextDouble() * 0.1F;
               double var33 = (double)var3.getZ() + var4.nextDouble();
               var2.addParticle(ъН.LARGE_SMOKE, var23, var28, var33, 0.0, 0.0, 0.0);
            }
         }
      } else {
         for (int var7 = 0; var7 < 3; var7++) {
            double var8 = (double)var3.getX() + var4.nextDouble();
            double var10 = (double)var3.getY() + var4.nextDouble() * 0.5 + 0.5;
            double var12 = (double)var3.getZ() + var4.nextDouble();
            var2.addParticle(ъН.LARGE_SMOKE, var8, var10, var12, 0.0, 0.0, 0.0);
         }
      }
   }

   public static void ъФ() {
      shapeDown = Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 1.0, 16.0);
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return shapeDown;
   }

   protected abstract boolean canBurn(йщ var1);

   public ТК(щя$ф var1, float var2) {
      super(var1);
      this.fireDamage = var2;
   }

   @Override
   public void onBlockHarvested(Вг var1, цМ var2, йщ var3, М3 var4) {
      if (!var1.isRemote()) {
         var1.playEvent((М3)null, 1009, var2, 0);
      }
   }

   public static йщ getFireForPlacement(O0 var0, цМ var1) {
      цМ var2 = var1.down();
      йщ var3 = var0.getBlockState(var2);
      return ПЕ.shouldLightSoulFire(var3.getBlock()) ? Рщ.SOUL_FIRE.getDefaultState() : ((1а)Рщ.FIRE).getStateForPlacement(var0, var1);
   }

   @Override
   public void onBlockAdded(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      if (!var4.isIn(var1.getBlock())) {
         if (canLightPortal(var2)) {
            Optional var6 = 0р.func_242964_a(var2, var3, 弟l$ы.X);
            if (var6.isPresent()) {
               ((0р)var6.get()).placePortalBlocks();
               return;
            }
         }

         if (!var1.isValidPosition(var2, var3)) {
            var2.removeBlock(var3, false);
         }
      }
   }

   private static boolean shouldLightPortal(Вг var0, цМ var1, 弟l var2) {
      if (!canLightPortal(var0)) {
         return false;
      } else {
         цМ$Л var3 = var1.toMutable();
         boolean var4 = false;

         for (弟l var8 : 弟l.values()) {
            if (var0.getBlockState(var3.setPos(var1).move(var8)).isIn(Рщ.OBSIDIAN)) {
               var4 = true;
               break;
            }
         }

         if (!var4) {
            return false;
         } else {
            弟l$ы var9 = var2.getAxis().isHorizontal() ? var2.rotateYCCW().getAxis() : 弟l$Б.HORIZONTAL.func_244803_b(var0.rand);
            return 0р.func_242964_a(var0, var1, var9).isPresent();
         }
      }
   }

   public static boolean canLightBlock(Вг var0, цМ var1, 弟l var2) {
      йщ var3 = var0.getBlockState(var1);
      return !var3.isAir() ? false : getFireForPlacement(var0, var1).isValidPosition(var0, var1) || shouldLightPortal(var0, var1, var2);
   }

   private static boolean canLightPortal(Вг var0) {
      return var0.getDimensionKey() == Вг.OVERWORLD || var0.getDimensionKey() == Вг.THE_NETHER;
   }

   @Override
   public void onEntityCollision(йщ var1, Вг var2, цМ var3, ЪЮ var4) {
      if (!var4.isImmuneToFire()) {
         var4.forceFireTicks(var4.getFireTimer() + 1);
         if (var4.getFireTimer() == 0) {
            var4.setFire(8);
         }

         var4.attackEntityFrom(ЪЭ.IN_FIRE, this.fireDamage);
      }

      super.onEntityCollision(var1, var2, var3, var4);
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      return getFireForPlacement(var1.getWorld(), var1.getPos());
   }
}
