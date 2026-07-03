package sg;

import java.util.function.Consumer;

public abstract class 衣Й extends 2Г implements Consumer {
   protected abstract int getSourceLevel(long var1);

   @Override
   protected int computeLevel(long var1, long var3, int var5) {
      int var6 = var5;
      ъС var7 = new ъС(var1);
      int var8 = var7.x;
      int var9 = var7.z;

      for (int var10 = -1; var10 <= 1; var10++) {
         for (int var11 = -1; var11 <= 1; var11++) {
            long var12 = ъС.asLong(var8 + var10, var9 + var11);
            if (var12 == var1) {
               var12 = ъС.SENTINEL;
            }

            if (var12 != var3) {
               int var14 = this.getEdgeLevel(var12, var1, this.getLevel(var12));
               if (var6 > var14) {
                  var6 = var14;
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
      return var1 == ъС.SENTINEL ? this.getSourceLevel(var3) : var5 + 1;
   }

   @Override
   protected boolean isRoot(long var1) {
      return var1 == ъС.SENTINEL;
   }

   protected 衣Й(int var1, int var2, int var3) {
      super(var1, var2, var3);
   }

   public void updateSourceLevel(long var1, int var3, boolean var4) {
      this.scheduleUpdate(ъС.SENTINEL, var1, var3, var4);
   }

   @Override
   protected void notifyNeighbors(long var1, int var3, boolean var4) {
      ъС var5 = new ъС(var1);
      int var6 = var5.x;
      int var7 = var5.z;

      for (int var8 = -1; var8 <= 1; var8++) {
         for (int var9 = -1; var9 <= 1; var9++) {
            long var10 = ъС.asLong(var6 + var8, var7 + var9);
            if (var10 != var1) {
               this.propagateLevel(var1, var10, var3, var4);
            }
         }
      }
   }
}
