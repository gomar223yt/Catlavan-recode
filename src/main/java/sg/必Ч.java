package sg;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.util.Set;
import java.util.function.Predicate;

public class 必Ч implements Predicate {
   Се data = new Се(9, 256);
   Predicate IS_NOT_AIR;
   Predicate BLOCKS_MOVEMENT;
   Predicate heightLimitPredicate;
   чы chunk;

   public void setDataArray(long[] var1) {
      System.arraycopy(var1, 0, this.data.getBackingLongArray(), 0, var1.length);
   }

   private int getHeight(int var1) {
      return this.data.getAt(var1);
   }

   public static void кОк() {
      IS_NOT_AIR = var0 -> !var0.isAir();
      BLOCKS_MOVEMENT = var0 -> var0.getMaterial().blocksMovement();
   }

   public static void updateChunkHeightmaps(чы var0, Set var1) {
      int var2 = var1.size();
      ObjectArrayList var3 = new ObjectArrayList(var2);
      ObjectListIterator var4 = var3.iterator();
      int var5 = var0.getTopFilledSegment() + 16;
      цМ$Л var6 = new цМ$Л();

      for (int var7 = 0; var7 < 16; var7++) {
         for (int var8 = 0; var8 < 16; var8++) {
            for (必Ч$西 var10 : var1) {
               var3.add(var0.getHeightmap(var10));
            }

            for (int var12 = var5 - 1; var12 >= 0; var12--) {
               var6.setPos(var7, var12, var8);
               йщ var13 = var0.getBlockState(var6);
               if (!var13.isIn(Рщ.AIR)) {
                  while (var4.hasNext()) {
                     必Ч var11 = (必Ч)var4.next();
                     if (var11.heightLimitPredicate.test(var13)) {
                        var11.set(var7, var8, var12 + 1);
                        var4.remove();
                     }
                  }

                  if (var3.isEmpty()) {
                     break;
                  }

                  var4.back(var2);
               }
            }
         }
      }
   }

   private static int getDataArrayIndex(int var0, int var1) {
      return var0 + var1 * 16;
   }

   private void set(int var1, int var2, int var3) {
      this.data.setAt(getDataArrayIndex(var1, var2), var3);
   }

   public long[] getDataArray() {
      return this.data.getBackingLongArray();
   }

   public 必Ч(чы var1, 必Ч$西 var2) {
      this.heightLimitPredicate = var2.getHeightLimitPredicate();
      this.chunk = var1;
   }

   public boolean update(int var1, int var2, int var3, йщ var4) {
      int var5 = this.getHeight(var1, var3);
      if (var2 <= var5 - 2) {
         return false;
      } else {
         if (this.heightLimitPredicate.test(var4)) {
            if (var2 >= var5) {
               this.set(var1, var3, var2 + 1);
               return true;
            }
         } else if (var5 - 1 == var2) {
            цМ$Л var6 = new цМ$Л();

            for (int var7 = var2 - 1; var7 >= 0; var7--) {
               var6.setPos(var1, var7, var3);
               if (this.heightLimitPredicate.test(this.chunk.getBlockState(var6))) {
                  this.set(var1, var3, var7 + 1);
                  return true;
               }
            }

            this.set(var1, var3, 0);
            return true;
         }

         return false;
      }
   }

   public int getHeight(int var1, int var2) {
      return this.getHeight(getDataArrayIndex(var1, var2));
   }
}
