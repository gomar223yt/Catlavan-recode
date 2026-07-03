package sg;

import org.apache.commons.lang3.mutable.MutableInt;

public final class Иъ extends АЩ implements жА, Бй {
   уЮ storage;
   static 弟l[] DIRECTIONS;
   static 弟l[] CARDINALS;

   @Override
   public String getDebugString(long var1) {
      return super.getDebugString(var1) + (((5л)this.storage).isAboveWorld(var1) ? "*" : "");
   }

   public static void РЩ() {
      DIRECTIONS = 弟l.values();
      CARDINALS = new 弟l[]{弟l.NORTH, 弟l.SOUTH, 弟l.WEST, 弟l.EAST};
   }

   @Override
   protected void scheduleUpdate(long var1) {
      ((5л)this.storage).processAllLevelUpdates();
      long var3 = Гд.worldToSection(var1);
      if (((5л)this.storage).hasSection(var3)) {
         super.scheduleUpdate(var1);
      } else {
         for (var1 = цМ.atSectionBottomY(var1);
            !((5л)this.storage).hasSection(var3) && !((5л)this.storage).isAboveWorld(var3);
            var1 = цМ.offset(var1, 0, 16, 0)
         ) {
            var3 = Гд.withOffset(var3, 弟l.UP);
         }

         if (((5л)this.storage).hasSection(var3)) {
            super.scheduleUpdate(var1);
         }
      }
   }

   @Override
   protected int getEdgeLevel(long var1, long var3, int var5) {
      if (var3 == Long.MAX_VALUE) {
         return 15;
      } else {
         if (var1 == Long.MAX_VALUE) {
            if (!((5л)this.storage).func_215551_l(var3)) {
               return 15;
            }

            var5 = 0;
         }

         if (var5 >= 15) {
            return var5;
         } else {
            MutableInt var6 = new MutableInt();
            йщ var7 = this.getBlockAndOpacity(var3, var6);
            if (var6.getValue() >= 15) {
               return 15;
            } else {
               int var8 = цМ.unpackX(var1);
               int var9 = цМ.unpackY(var1);
               int var10 = цМ.unpackZ(var1);
               int var11 = цМ.unpackX(var3);
               int var12 = цМ.unpackY(var3);
               int var13 = цМ.unpackZ(var3);
               boolean var14 = var8 == var11 && var10 == var13;
               int var15 = Integer.signum(var11 - var8);
               int var16 = Integer.signum(var12 - var9);
               int var17 = Integer.signum(var13 - var10);
               弟l var18;
               if (var1 == Long.MAX_VALUE) {
                  var18 = 弟l.DOWN;
               } else {
                  var18 = 弟l.byLong(var15, var16, var17);
               }

               йщ var19 = this.getBlockAndOpacity(var1, (MutableInt)null);
               if (var18 != null) {
                  9Ы var20 = this.getVoxelShape(var19, var1, var18);
                  9Ы var21 = this.getVoxelShape(var7, var3, var18.getOpposite());
                  if (OЯ.faceShapeCovers(var20, var21)) {
                     return 15;
                  }
               } else {
                  9Ы var24 = this.getVoxelShape(var19, var1, 弟l.DOWN);
                  if (OЯ.faceShapeCovers(var24, OЯ.empty())) {
                     return 15;
                  }

                  int var26 = var14 ? -1 : 0;
                  弟l var22 = 弟l.byLong(var15, var26, var17);
                  if (var22 == null) {
                     return 15;
                  }

                  9Ы var23 = this.getVoxelShape(var7, var3, var22.getOpposite());
                  if (OЯ.faceShapeCovers(OЯ.empty(), var23)) {
                     return 15;
                  }
               }

               boolean var25 = var1 == Long.MAX_VALUE || var14 && var9 > var12;
               return var25 && var5 == 0 && var6.getValue() == 0 ? 0 : var5 + Math.max(1, var6.getValue());
            }
         }
      }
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

      long var21 = Гд.worldToSection(var1);
      1Ъ var9 = ((5л)this.storage).getArray(var21, true);

      for (弟l var13 : DIRECTIONS) {
         long var14 = цМ.offset(var1, var13);
         long var16 = Гд.worldToSection(var14);
         1Ъ var18;
         if (var21 == var16) {
            var18 = var9;
         } else {
            var18 = ((5л)this.storage).getArray(var16, true);
         }

         if (var18 != null) {
            if (var14 != var3) {
               int var23 = this.getEdgeLevel(var14, var1, this.getLevelFromArray(var18, var14));
               if (var6 > var23) {
                  var6 = var23;
               }

               if (var6 == 0) {
                  return var6;
               }
            }
         } else if (var13 != 弟l.DOWN) {
            for (var14 = цМ.atSectionBottomY(var14);
               !((5л)this.storage).hasSection(var16) && !((5л)this.storage).isAboveWorld(var16);
               var14 = цМ.offset(var14, 0, 16, 0)
            ) {
               var16 = Гд.withOffset(var16, 弟l.UP);
            }

            1Ъ var19 = ((5л)this.storage).getArray(var16, true);
            if (var14 != var3) {
               int var20;
               if (var19 != null) {
                  var20 = this.getEdgeLevel(var14, var1, this.getLevelFromArray(var19, var14));
               } else {
                  var20 = ((5л)this.storage).isSectionEnabled(var16) ? 0 : 15;
               }

               if (var6 > var20) {
                  var6 = var20;
               }

               if (var6 == 0) {
                  return var6;
               }
            }
         }
      }

      return var6;
   }

   public Иъ(й弟 var1) {
      super(var1, ЮЦ.SKY, new 5л(var1));
   }

   @Override
   protected void notifyNeighbors(long var1, int var3, boolean var4) {
      long var5 = Гд.worldToSection(var1);
      int var7 = цМ.unpackY(var1);
      int var8 = Гд.mask(var7);
      int var9 = Гд.toChunk(var7);
      int var10;
      if (var8 != 0) {
         var10 = 0;
      } else {
         int var11 = 0;

         while (!((5л)this.storage).hasSection(Гд.withOffset(var5, 0, -var11 - 1, 0)) && ((5л)this.storage).isAboveBottom(var9 - var11 - 1)) {
            var11++;
         }

         var10 = var11;
      }

      long var28 = цМ.offset(var1, 0, -1 - var10 * 16, 0);
      long var13 = Гд.worldToSection(var28);
      if (var5 == var13 || ((5л)this.storage).hasSection(var13)) {
         this.propagateLevel(var1, var28, var3, var4);
      }

      long var15 = цМ.offset(var1, 弟l.UP);
      long var17 = Гд.worldToSection(var15);
      if (var5 == var17 || ((5л)this.storage).hasSection(var17)) {
         this.propagateLevel(var1, var15, var3, var4);
      }

      for (弟l var22 : CARDINALS) {
         int var23 = 0;

         do {
            long var24 = цМ.offset(var1, var22.getXOffset(), -var23, var22.getZOffset());
            long var26 = Гд.worldToSection(var24);
            if (var5 == var26) {
               this.propagateLevel(var1, var24, var3, var4);
               break;
            }

            if (((5л)this.storage).hasSection(var26)) {
               this.propagateLevel(var1, var24, var3, var4);
            }
         } while (++var23 > var10 * 16);
      }
   }
}
