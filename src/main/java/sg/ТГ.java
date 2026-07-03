package sg;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.mojang.datafixers.util.Pair;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ТГ implements Шй {
   int frameHeight;
   List animationFrames;
   int frameTime;
   5Б SERIALIZER;
   ТГ EMPTY;
   int frameWidth;
   boolean interpolate;

   public int getFrameHeight(int var1) {
      return this.frameHeight == -1 ? var1 : this.frameHeight;
   }

   public int getFrameIndex(int var1) {
      return ((Ух)this.animationFrames.get(var1)).getFrameIndex();
   }

   public int getFrameTimeSingle(int var1) {
      Ух var2 = this.getAnimationFrame(var1);
      return var2.hasNoTime() ? this.frameTime : var2.getFrameTime();
   }

   public static void _у/* $VF was: 4у*/() {
      SERIALIZER = new 5Б();
      EMPTY = new Не(Lists.newArrayList(), -1, -1, 1, false);
   }

   public ТГ(List var1, int var2, int var3, int var4, boolean var5) {
      this.animationFrames = var1;
      this.frameWidth = var2;
      this.frameHeight = var3;
      this.frameTime = var4;
      this.interpolate = var5;
   }

   private Ух getAnimationFrame(int var1) {
      return (Ух)this.animationFrames.get(var1);
   }

   public int getFrameCount() {
      return this.animationFrames.size();
   }

   public Pair getSpriteSize(int var1, int var2) {
      Pair var3 = this.getFrameSize(var1, var2);
      int var4 = (Integer)var3.getFirst();
      int var5 = (Integer)var3.getSecond();
      if (isMultipleOf(var1, var4) && isMultipleOf(var2, var5)) {
         return var3;
      } else {
         throw new IllegalArgumentException(String.format("Image size %s,%s is not multiply of frame size %s,%s", var1, var2, var4, var5));
      }
   }

   public boolean isInterpolate() {
      return this.interpolate;
   }

   private Pair getFrameSize(int var1, int var2) {
      if (this.frameWidth != -1) {
         return this.frameHeight != -1 ? Pair.of(this.frameWidth, this.frameHeight) : Pair.of(this.frameWidth, var2);
      } else if (this.frameHeight != -1) {
         return Pair.of(var1, this.frameHeight);
      } else {
         int var3 = Math.min(var1, var2);
         return Pair.of(var3, var3);
      }
   }

   private static boolean isMultipleOf(int var0, int var1) {
      return var0 / var1 * var1 == var0;
   }

   public Set getFrameIndexSet() {
      HashSet var1 = Sets.newHashSet();

      for (Ух var3 : this.animationFrames) {
         var1.add(var3.getFrameIndex());
      }

      return var1;
   }

   public int getFrameWidth(int var1) {
      return this.frameWidth == -1 ? var1 : this.frameWidth;
   }

   public int getFrameTime() {
      return this.frameTime;
   }
}
