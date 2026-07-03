package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Function;

public class Й9 extends Ю4 implements Function {
   public void buildSurface(Random var1, чы var2, 1У var3, int var4, int var5, int var6, double var7, йщ var9, йщ var10, int var11, long var12, а7 var14) {
      this.buildSurface(var1, var2, var3, var4, var5, var6, var7, var9, var10, var14.getTop(), var14.getUnder(), var14.getUnderWaterMaterial(), var11);
   }

   public Й9(Codec var1) {
      super(var1);
   }

   protected void buildSurface(
      Random var1, чы var2, 1У var3, int var4, int var5, int var6, double var7, йщ var9, йщ var10, йщ var11, йщ var12, йщ var13, int var14
   ) {
      йщ var15 = var11;
      йщ var16 = var12;
      цМ$Л var17 = new цМ$Л();
      int var18 = -1;
      int var19 = (int)(var7 / 3.0 + 3.0 + var1.nextDouble() * 0.25);
      int var20 = var4 & 15;
      int var21 = var5 & 15;

      for (int var22 = var6; var22 >= 0; var22--) {
         var17.setPos(var20, var22, var21);
         йщ var23 = var2.getBlockState(var17);
         if (var23.isAir()) {
            var18 = -1;
         } else if (var23.isIn(var9.getBlock())) {
            if (var18 == -1) {
               if (var19 <= 0) {
                  var15 = Рщ.AIR.getDefaultState();
                  var16 = var9;
               } else if (var22 >= var14 - 4 && var22 <= var14 + 1) {
                  var15 = var11;
                  var16 = var12;
               }

               if (var22 < var14 && (var15 == null || var15.isAir())) {
                  if (var3.getTemperature(var17.setPos(var4, var22, var5)) < 0.15F) {
                     var15 = Рщ.ICE.getDefaultState();
                  } else {
                     var15 = var10;
                  }

                  var17.setPos(var20, var22, var21);
               }

               var18 = var19;
               if (var22 >= var14 - 1) {
                  var2.setBlockState(var17, var15, false);
               } else if (var22 < var14 - 7 - var19) {
                  var15 = Рщ.AIR.getDefaultState();
                  var16 = var9;
                  var2.setBlockState(var17, var13, false);
               } else {
                  var2.setBlockState(var17, var16, false);
               }
            } else if (var18 > 0) {
               var18--;
               var2.setBlockState(var17, var16, false);
               if (var18 == 0 && var16.isIn(Рщ.SAND) && var19 > 1) {
                  var18 = var1.nextInt(4) + Math.max(0, var22 - 63);
                  var16 = var16.isIn(Рщ.RED_SAND) ? Рщ.RED_SANDSTONE.getDefaultState() : Рщ.SANDSTONE.getDefaultState();
               }
            }
         }
      }
   }
}
