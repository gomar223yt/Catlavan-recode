package sg;

import it.unimi.dsi.fastutil.longs.Long2ByteMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet;
import java.util.function.LongPredicate;

public abstract class 2Г implements жА, Бй {
   Long2ByteMap propagationLevels;
   int minLevelToUpdate;
   int levelCount;
   boolean needsUpdate;
   LongLinkedOpenHashSet[] updatesByLevel;

   protected void scheduleUpdate(long var1, long var3, int var5, boolean var6) {
      this.propagateLevel(var1, var3, var5, this.getLevel(var3), this.propagationLevels.get(var3) & 255, var6);
      this.needsUpdate = this.minLevelToUpdate < this.levelCount;
   }

   protected final int processUpdates(int var1) {
      if (this.minLevelToUpdate >= this.levelCount) {
         return var1;
      } else {
         while (this.minLevelToUpdate < this.levelCount && var1 > 0) {
            var1--;
            LongLinkedOpenHashSet var2 = this.updatesByLevel[this.minLevelToUpdate];
            long var3 = var2.removeFirstLong();
            int var5 = УХ.clamp(this.getLevel(var3), 0, this.levelCount - 1);
            if (var2.isEmpty()) {
               this.updateMinLevel(this.levelCount);
            }

            int var6 = this.propagationLevels.remove(var3) & 255;
            if (var6 < var5) {
               this.setLevel(var3, var6);
               this.notifyNeighbors(var3, var6, true);
            } else if (var6 > var5) {
               this.addToUpdate(var3, var6, this.minLevel(this.levelCount - 1, var6));
               this.setLevel(var3, this.levelCount - 1);
               this.notifyNeighbors(var3, var5, false);
            }
         }

         this.needsUpdate = this.minLevelToUpdate < this.levelCount;
         return var1;
      }
   }

   private void addToUpdate(long var1, int var3, int var4) {
      this.propagationLevels.put(var1, (byte)var3);
      this.updatesByLevel[var4].add(var1);
      if (this.minLevelToUpdate > var4) {
         this.minLevelToUpdate = var4;
      }
   }

   protected abstract void notifyNeighbors(long var1, int var3, boolean var4);

   protected abstract int getLevel(long var1);

   private void removeToUpdate(long var1, int var3, int var4, boolean var5) {
      if (var5) {
         this.propagationLevels.remove(var1);
      }

      this.updatesByLevel[var3].remove(var1);
      if (this.updatesByLevel[var3].isEmpty() && this.minLevelToUpdate == var3) {
         this.updateMinLevel(var4);
      }
   }

   protected abstract int computeLevel(long var1, long var3, int var5);

   protected abstract boolean isRoot(long var1);

   protected void scheduleUpdate(long var1) {
      this.scheduleUpdate(var1, var1, this.levelCount - 1, false);
   }

   protected void cancelUpdate(long var1) {
      int var3 = this.propagationLevels.get(var1) & 255;
      if (var3 != 255) {
         int var4 = this.getLevel(var1);
         int var5 = this.minLevel(var4, var3);
         this.removeToUpdate(var1, var5, this.levelCount, true);
         this.needsUpdate = this.minLevelToUpdate < this.levelCount;
      }
   }

   private void propagateLevel(long var1, long var3, int var5, int var6, int var7, boolean var8) {
      if (!this.isRoot(var3)) {
         var5 = УХ.clamp(var5, 0, this.levelCount - 1);
         var6 = УХ.clamp(var6, 0, this.levelCount - 1);
         boolean var9;
         if (var7 == 255) {
            var9 = true;
            var7 = var6;
         } else {
            var9 = false;
         }

         int var10;
         if (var8) {
            var10 = Math.min(var7, var5);
         } else {
            var10 = УХ.clamp(this.computeLevel(var3, var1, var5), 0, this.levelCount - 1);
         }

         int var11 = this.minLevel(var6, var7);
         if (var6 != var10) {
            int var12 = this.minLevel(var6, var10);
            if (var11 != var12 && !var9) {
               this.removeToUpdate(var3, var11, var12, false);
            }

            this.addToUpdate(var3, var10, var12);
         } else if (!var9) {
            this.removeToUpdate(var3, var11, this.levelCount, true);
         }
      }
   }

   protected abstract int getEdgeLevel(long var1, long var3, int var5);

   protected _Г/* $VF was: 2Г*/(int var1, int var2, int var3) {
      if (var1 >= 254) {
         throw new IllegalArgumentException("Level count must be < 254.");
      } else {
         this.levelCount = var1;
         this.updatesByLevel = new LongLinkedOpenHashSet[var1];
         int var4 = var2;
         int var5 = var3;
         if (this.getClass() == Нп.class || this.getClass() == Иъ.class) {
            var4 = Math.max(var2, 8192);
            var5 = Math.max(var3, 8192);
         } else if (this.getClass() == ФС.class || this.getClass() == 5л.class) {
            var4 = Math.max(var2, 2048);
            var5 = Math.max(var3, 2048);
         }

         for (int var6 = 0; var6 < var1; var6++) {
            this.updatesByLevel[var6] = new 2Г$西(this, var4, 0.5F, var2);
         }

         this.propagationLevels = new 2Г$ф(this, var5, 0.5F, var3);
         this.propagationLevels.defaultReturnValue((byte)-1);
         this.minLevelToUpdate = var1;
      }
   }

   protected final void propagateLevel(long var1, long var3, int var5, boolean var6) {
      int var7 = this.propagationLevels.get(var3) & 255;
      int var8 = УХ.clamp(this.getEdgeLevel(var1, var3, var5), 0, this.levelCount - 1);
      if (var6) {
         this.propagateLevel(var1, var3, var8, this.getLevel(var3), var7, true);
      } else {
         int var9;
         boolean var10;
         if (var7 == 255) {
            var10 = true;
            var9 = УХ.clamp(this.getLevel(var3), 0, this.levelCount - 1);
         } else {
            var9 = var7;
            var10 = false;
         }

         if (var8 == var9) {
            this.propagateLevel(var1, var3, this.levelCount - 1, var10 ? var9 : this.getLevel(var3), var7, false);
         }
      }
   }

   protected abstract void setLevel(long var1, int var3);

   protected final boolean needsUpdate() {
      return this.needsUpdate;
   }

   public void func_227465_a_(LongPredicate var1) {
      LongArrayList var2 = new LongArrayList();
      this.propagationLevels.keySet().forEach(var2x -> {
         if (var1.test(var2x)) {
            var2.add(var2x);
         }
      });
      var2.forEach(this::cancelUpdate);
   }

   public int func_227467_c_() {
      return this.propagationLevels.size();
   }

   protected int queuedUpdateSize() {
      return this.propagationLevels.size();
   }

   private int minLevel(int var1, int var2) {
      int var3 = var1;
      if (var1 > var2) {
         var3 = var2;
      }

      if (var3 > this.levelCount - 1) {
         var3 = this.levelCount - 1;
      }

      return var3;
   }

   private void updateMinLevel(int var1) {
      int var2 = this.minLevelToUpdate;
      this.minLevelToUpdate = var1;

      for (int var3 = var2 + 1; var3 < var1; var3++) {
         if (!this.updatesByLevel[var3].isEmpty()) {
            this.minLevelToUpdate = var3;
            break;
         }
      }
   }
}
