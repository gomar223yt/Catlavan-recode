package catlavan.util;

import catlavan.lib.optifine.Config;
import java.util.ArrayList;
import java.util.Map;
import java.util.function.Supplier;
import sg.19;
import sg.Вг;
import sg.Пх;
import sg.УХ;
import sg.ЪЮ;
import sg.кН;
import sg.цМ;
import sg.弟l;

public class ChunkSectionHeightProvider implements Supplier {
   static int SECTION_COUNT = 0;
   弟l[][] facingsByMask;
   static 弟l[][] oppositeFacingsByMask;
   static int lastSectionY = -1;
   static int maxSectionY = 0;
   static Вг cachedWorld;
   static int cachedChunkX = 11;
   static int cachedChunkZ = 10;

   public static 弟l[] getFacingsForMask(int var0) {
      int var1 = ~var0 & 63;
      return oppositeFacingsByMask[var1];
   }

   public static void clearCache() {
      cachedWorld = null;
   }

   private static 弟l[][] buildFacingArrays(boolean var0) {
      byte var1 = 64;
      弟l[][] var2 = new 弟l[var1][];

      for (int var3 = 0; var3 < var1; var3++) {
         ArrayList var4 = new ArrayList();

         for (int var5 = 0; var5 < 弟l.VALUES.length; var5++) {
            弟l var6 = 弟l.VALUES[var5];
            弟l var7 = var0 ? var6.getOpposite() : var6;
            int var8 = 1 << var7.ordinal();
            if ((var3 & var8) != 0) {
               var4.add(var6);
            }
         }

         弟l[] var9 = var4.toArray(new 弟l[var4.size()]);
         var2[var3] = var9;
      }

      return var2;
   }

   public static boolean isFirstPass() {
      return SECTION_COUNT == 0;
   }

   public static void reset() {
      facingsByMask = buildFacingArrays(false);
      oppositeFacingsByMask = buildFacingArrays(true);
      SECTION_COUNT = 0;
      lastSectionY = -1;
      maxSectionY = 16;
      cachedWorld = null;
      cachedChunkX = Integer.MIN_VALUE;
      cachedChunkZ = Integer.MIN_VALUE;
   }

   public static int computeMaxSectionY(Вг var0, ЪЮ var1, int var2) {
      int var3 = УХ.floor(var1.getPosX()) >> 4;
      int var4 = УХ.floor(var1.getPosY()) >> 4;
      int var5 = УХ.floor(var1.getPosZ()) >> 4;
      var4 = Config.clampInt(var4, 0, 15);
      Пх var6 = var0.getChunk(var3, var5);
      int var7 = var3 - var2;
      int var8 = var3 + var2;
      int var9 = var5 - var2;
      int var10 = var5 + var2;
      if (var0 != cachedWorld || var3 != cachedChunkX || var5 != cachedChunkZ) {
         SECTION_COUNT = 0;
         maxSectionY = 16;
         cachedWorld = var0;
         cachedChunkX = var3;
         cachedChunkZ = var5;
      }

      if (SECTION_COUNT == 0) {
         lastSectionY = -1;
      }

      int var11 = lastSectionY;
      switch (SECTION_COUNT) {
         case 0:
            var8 = var3;
            var10 = var5;
            break;
         case 1:
            var7 = var3;
            var10 = var5;
            break;
         case 2:
            var8 = var3;
            var9 = var5;
            break;
         case 3:
            var7 = var3;
            var9 = var5;
      }

      for (int var12 = var7; var12 < var8; var12++) {
         for (int var13 = var9; var13 < var10; var13++) {
            Пх var14 = var0.getChunk(var12, var13);
            if (!var14.isEmpty()) {
               кН[] var15 = var14.getSections();

               for (int var16 = var15.length - 1; var16 > var11; var16--) {
                  кН var17 = var15[var16];
                  if (var17 != null && !var17.isEmpty()) {
                     if (var16 > var11) {
                        var11 = var16;
                     }
                     break;
                  }
               }

               Map var21 = var14.getTileEntityMap();
               if (!var21.isEmpty()) {
                  for (цМ var18 : var21.keySet()) {
                     int var19 = var18.getY() >> 4;
                     if (var19 > var11) {
                        var11 = var19;
                     }
                  }
               }

               19[] var22 = var14.getEntityLists();

               for (int var24 = var22.length - 1; var24 > var11; var24--) {
                  19 var25 = var22[var24];
                  if (!var25.isEmpty() && (var14 != var6 || var24 != var4 || var25.size() != 1)) {
                     if (var24 > var11) {
                        var11 = var24;
                     }
                     break;
                  }
               }
            }
         }
      }

      if (SECTION_COUNT < 3) {
         lastSectionY = var11;
         var11 = maxSectionY;
      } else {
         maxSectionY = var11;
         lastSectionY = -1;
      }

      SECTION_COUNT = (SECTION_COUNT + 1) % 4;
      return var11 << 4;
   }

   static {
      кУ = 0;
   }
}
