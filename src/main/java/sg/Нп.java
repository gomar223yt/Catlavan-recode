package sg;

import org.apache.commons.lang3.mutable.MutableInt;

public final class Нп extends АЩ implements жА, Бй {
   цМ$Л scratchPos = new цМ$Л();
   уЮ storage;
   й弟 chunkProvider;
   static 弟l[] DIRECTIONS;

   public Нп(й弟 var1) {
      super(var1, ЮЦ.BLOCK, new ФС(var1));
   }

   @Override
   public void func_215623_a(цМ var1, int var2) {
      ((ФС)this.storage).processAllLevelUpdates();
      this.scheduleUpdate(Long.MAX_VALUE, var1.toLong(), 15 - var2, true);
   }

   private int getLightValue(long var1) {
      int var3 = цМ.unpackX(var1);
      int var4 = цМ.unpackY(var1);
      int var5 = цМ.unpackZ(var1);
      O0 var6 = this.chunkProvider.getChunkForLight(var3 >> 4, var5 >> 4);
      return var6 != null ? var6.getLightValue(this.scratchPos.setPos(var3, var4, var5)) : 0;
   }

   @Override
   protected void notifyNeighbors(long var1, int var3, boolean var4) {
      long var5 = Гд.worldToSection(var1);

      for (弟l var10 : DIRECTIONS) {
         long var11 = цМ.offset(var1, var10);
         long var13 = Гд.worldToSection(var11);
         if (var5 == var13 || ((ФС)this.storage).hasSection(var13)) {
            this.propagateLevel(var1, var11, var3, var4);
         }
      }
   }

   public static void вр() {
      DIRECTIONS = 弟l.values();
   }

   @Override
   protected int computeLevel(long var1, long var3, int var5) {
      int var6 = var5;
      if (Long.MAX_VALUE != var3) {
         int var7 = this.getEdgeLevel(Long.MAX_VALUE, var1, 0);
         if (var5 > var7) {
            var6 = var7;
         }

         if (var6 == 0) {
            return var6;
         }
      }

      long var20 = Гд.worldToSection(var1);
      1Ъ var9 = ((ФС)this.storage).getArray(var20, true);

      for (弟l var13 : DIRECTIONS) {
         long var14 = цМ.offset(var1, var13);
         if (var14 != var3) {
            long var16 = Гд.worldToSection(var14);
            1Ъ var18;
            if (var20 == var16) {
               var18 = var9;
            } else {
               var18 = ((ФС)this.storage).getArray(var16, true);
            }

            if (var18 != null) {
               int var19 = this.getEdgeLevel(var14, var1, this.getLevelFromArray(var18, var14));
               if (var6 > var19) {
                  var6 = var19;
               }

               if (var6 == 0) {
                  return var6;
               }
            }
         }
      }

      return var6;
   }

   @Override
   protected int getEdgeLevel(long var1, long var3, int var5) {
      if (var3 == Long.MAX_VALUE) {
         return 15;
      } else if (var1 == Long.MAX_VALUE) {
         return var5 + 15 - this.getLightValue(var3);
      } else if (var5 >= 15) {
         return var5;
      } else {
         int var6 = Integer.signum(цМ.unpackX(var3) - цМ.unpackX(var1));
         int var7 = Integer.signum(цМ.unpackY(var3) - цМ.unpackY(var1));
         int var8 = Integer.signum(цМ.unpackZ(var3) - цМ.unpackZ(var1));
         弟l var9 = 弟l.byLong(var6, var7, var8);
         if (var9 == null) {
            return 15;
         } else {
            MutableInt var10 = new MutableInt();
            йщ var11 = this.getBlockAndOpacity(var3, var10);
            if (var10.getValue() >= 15) {
               return 15;
            } else {
               йщ var12 = this.getBlockAndOpacity(var1, (MutableInt)null);
               9Ы var13 = this.getVoxelShape(var12, var1, var9);
               9Ы var14 = this.getVoxelShape(var11, var3, var9.getOpposite());
               return OЯ.faceShapeCovers(var13, var14) ? 15 : var5 + Math.max(1, var10.getValue());
            }
         }
      }
   }
}
