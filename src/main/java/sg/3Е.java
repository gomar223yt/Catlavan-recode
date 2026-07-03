package sg;

import java.util.Objects;
import java.util.Optional;
import java.util.Random;

public class 3Е extends ф9 implements Ж弟 {
   Random random;

   @Override
   public _8 onItemUse(西П var1) {
      Вг var2 = var1.getWorld();
      цМ var3 = var1.getPos();
      цМ var4 = var3.offset(var1.getFace());
      if (applyBonemeal(var1.getItem(), var2, var3)) {
         if (!var2.isRemote) {
            var2.playEvent(2005, var3, 0);
         }

         return _8.func_233537_a_(var2.isRemote);
      } else {
         йщ var5 = var2.getBlockState(var3);
         boolean var6 = var5.isSolidSide(var2, var3, var1.getFace());
         if (var6 && growSeagrass(var1.getItem(), var2, var4, var1.getFace())) {
            if (!var2.isRemote) {
               var2.playEvent(2005, var4, 0);
            }

            return _8.func_233537_a_(var2.isRemote);
         } else {
            return _8.PASS;
         }
      }
   }

   public static boolean applyBonemeal(мЕ var0, Вг var1, цМ var2) {
      йщ var3 = var1.getBlockState(var2);
      if (var3.getBlock() instanceof Ж0) {
         Ж0 var4 = (Ж0)var3.getBlock();
         if (var4.canGrow(var1, var2, var3, var1.isRemote)) {
            if (var1 instanceof Oм) {
               if (var4.canUseBonemeal(var1, var1.rand, var2, var3)) {
                  var4.grow((Oм)var1, var1.rand, var2, var3);
               }

               var0.shrink(1);
            }

            return true;
         }
      }

      return false;
   }

   public static boolean growSeagrass(мЕ var0, Вг var1, цМ var2, 弟l var3) {
      if (var1.getBlockState(var2).isIn(Рщ.WATER) && var1.getFluidState(var2).getLevel() == 8) {
         if (!(var1 instanceof Oм)) {
            return true;
         } else {
            label79:
            for (int var4 = 0; var4 < 128; var4++) {
               цМ var5 = var2;
               йщ var6 = Рщ.SEAGRASS.getDefaultState();

               for (int var7 = 0; var7 < var4 / 16; var7++) {
                  var5 = var5.add(random.nextInt(3) - 1, (random.nextInt(3) - 1) * random.nextInt(3) / 2, random.nextInt(3) - 1);
                  if (var1.getBlockState(var5).hasOpaqueCollisionShape(var1, var5)) {
                     continue label79;
                  }
               }

               Optional var9 = var1.func_242406_i(var5);
               if (Objects.equals(var9, Optional.of(Бк.WARM_OCEAN)) || Objects.equals(var9, Optional.of(Бк.DEEP_WARM_OCEAN))) {
                  if (var4 == 0 && var3 != null && var3.getAxis().isHorizontal()) {
                     var6 = (йщ)((Лм)Еи.WALL_CORALS.getRandomElement(var1.rand)).getDefaultState().with(еЭ.FACING, var3);
                  } else if (random.nextInt(4) == 0) {
                     var6 = ((Лм)Еи.UNDERWATER_BONEMEALS.getRandomElement(random)).getDefaultState();
                  }
               }

               if (var6.getBlock().isIn(Еи.WALL_CORALS)) {
                  for (int var8 = 0; !var6.isValidPosition(var1, var5) && var8 < 4; var8++) {
                     var6 = (йщ)var6.with(еЭ.FACING, 弟l$Б.HORIZONTAL.random(random));
                  }
               }

               if (var6.isValidPosition(var1, var5)) {
                  йщ var10 = var1.getBlockState(var5);
                  if (var10.isIn(Рщ.WATER) && var1.getFluidState(var5).getLevel() == 8) {
                     var1.setBlockState(var5, var6, 3);
                  } else if (var10.isIn(Рщ.SEAGRASS) && random.nextInt(10) == 0) {
                     ((Ж0)Рщ.SEAGRASS).grow((Oм)var1, random, var5, var10);
                  }
               }
            }

            var0.shrink(1);
            return true;
         }
      } else {
         return false;
      }
   }

   public _Е/* $VF was: 3Е*/(ф9$西 var1) {
      super(var1);
   }

   public static void spawnBonemealParticles(西Б var0, цМ var1, int var2) {
      if (var2 == 0) {
         var2 = 15;
      }

      йщ var3 = var0.getBlockState(var1);
      if (!var3.isAir()) {
         double var4 = 0.5;
         double var6;
         if (var3.isIn(Рщ.WATER)) {
            var2 *= 3;
            var6 = 1.0;
            var4 = 3.0;
         } else if (var3.isOpaqueCube(var0, var1)) {
            var1 = var1.up();
            var2 *= 3;
            var4 = 3.0;
            var6 = 1.0;
         } else {
            var6 = var3.getShape(var0, var1).getEnd(弟l$ы.Y);
         }

         var0.addParticle(ъН.HAPPY_VILLAGER, (double)var1.getX() + 0.5, (double)var1.getY() + 0.5, (double)var1.getZ() + 0.5, 0.0, 0.0, 0.0);

         for (int var8 = 0; var8 < var2; var8++) {
            double var9 = random.nextGaussian() * 0.02;
            double var11 = random.nextGaussian() * 0.02;
            double var13 = random.nextGaussian() * 0.02;
            double var15 = 0.5 - var4;
            double var17 = (double)var1.getX() + var15 + random.nextDouble() * var4 * 2.0;
            double var19 = (double)var1.getY() + random.nextDouble() * var6;
            double var21 = (double)var1.getZ() + var15 + random.nextDouble() * var4 * 2.0;
            if (!var0.getBlockState(new цМ(var17, var19, var21).down()).isAir()) {
               var0.addParticle(ъН.HAPPY_VILLAGER, var17, var19, var21, var9, var11, var13);
            }
         }
      }
   }
}
