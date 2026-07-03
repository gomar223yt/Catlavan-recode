package catlavan.util;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import sg.Лм;
import sg.Рщ;
import sg.УХ;
import sg.ЪЮ;
import sg.цМ;

public class BlockPositionUtil implements McContextHolder {
   public static цМ findNearestBlock(float var0, Лм var1) {
      return getPositionsInRadius(getPlayerBlockPos(), var0, 6, false, true, 0)
         .stream()
         .filter(var1x -> McContextHolder.mc.world.getBlockState(var1x).getBlock() == var1)
         .min(Comparator.comparing(var0x -> entityToBlockDistance(McContextHolder.mc.player, var0x)))
         .orElse(null);
   }

   public static List getPositionsInRadius(цМ var0, float var1, int var2, boolean var3, boolean var4, int var5) {
      ArrayList var6 = new ArrayList();
      int var7 = var0.getX();
      int var8 = var0.getY();
      int var9 = var0.getZ();

      for (int var10 = var7 - (int)var1; (float)var10 <= (float)var7 + var1; var10++) {
         for (int var11 = var9 - (int)var1; (float)var11 <= (float)var9 + var1; var11++) {
            for (int var12 = var4 ? var8 - (int)var1 : var8; (float)var12 < (var4 ? (float)var8 + var1 : (float)(var8 + var2)); var12++) {
               double var13 = (double)((var7 - var10) * (var7 - var10) + (var9 - var11) * (var9 - var11) + (var4 ? (var8 - var12) * (var8 - var12) : 0));
               if (var13 < (double)(var1 * var1) && (!var3 || var13 >= (double)((var1 - 1.0F) * (var1 - 1.0F)))) {
                  var6.add(new цМ(var10, var12 + var5, var11));
               }
            }
         }
      }

      return var6;
   }

   public static цМ findGroundBlock(int var0) {
      цМ var1 = getPlayerBlockPos().add(0, -1, 0);

      for (int var2 = var1.getX() - var0; var2 <= var1.getX() + var0; var2++) {
         for (int var3 = var1.getX() - var0; var3 <= var1.getZ() + var0; var3++) {
            if (McContextHolder.mc.world.getBlockState(new цМ(var2, var1.getY(), var3)).getBlock() != Рщ.AIR) {
               return new цМ(var2, var1.getY(), var3);
            }
         }
      }

      return var1;
   }

   public static цМ getPlayerBlockPos() {
      return McContextHolder.mc.player == null
         ? цМ.ZERO
         : new цМ(
            Math.floor(McContextHolder.mc.player.getPosX()), Math.floor(McContextHolder.mc.player.getPosY()), Math.floor(McContextHolder.mc.player.getPosZ())
         );
   }

   public static double entityToBlockDistance(ЪЮ var0, цМ var1) {
      return distance3D(var0.getPosX(), var0.getPosY(), var0.getPosZ(), (double)var1.getX(), (double)var1.getY(), (double)var1.getZ());
   }

   public static double distance3D(double var0, double var2, double var4, double var6, double var8, double var10) {
      double var12 = var0 - var6;
      double var14 = var2 - var8;
      double var16 = var4 - var10;
      return (double)УХ.sqrt(var12 * var12 + var14 * var14 + var16 * var16);
   }

   public static цМ findNearestNonAirBlock(float var0) {
      return getPositionsInRadius(getPlayerBlockPos(), var0, 6, false, true, 0)
         .stream()
         .filter(var0x -> McContextHolder.mc.world.getBlockState(var0x).getBlock() != Рщ.AIR)
         .min(Comparator.comparing(var0x -> entityToBlockDistance(McContextHolder.mc.player, var0x)))
         .orElse(null);
   }
}
