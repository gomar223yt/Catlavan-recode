package sg;

import catlavan.util.MathUtil2;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.google.gson.JsonDeserializer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

public class гЙ implements JsonDeserializer {
   int mipmapLevelStitcher;
   Set setStitchHolders = Sets.newHashSetWithExpectedSize(256);
   int currentWidth;
   List stitchSlots = Lists.newArrayListWithCapacity(256);
   int maxWidth;
   int maxHeight;
   static Comparator COMPARATOR_HOLDER;
   int currentHeight;

   public void addSprite(2Ч var1) {
      Л_ var2 = new Л_(var1, this.mipmapLevelStitcher);
      this.setStitchHolders.add(var2);
   }

   public int getCurrentWidth() {
      return this.currentWidth;
   }

   public гЙ(int var1, int var2, int var3) {
      this.mipmapLevelStitcher = var3;
      this.maxWidth = var1;
      this.maxHeight = var2;
   }

   public static void 西Й() {
      COMPARATOR_HOLDER = Comparator.<Л_, Integer>comparing(var0 -> -var0.height)
         .thenComparing(var0 -> -var0.width)
         .thenComparing(var0 -> var0.spriteInfo.getSpriteLocation());
   }

   public void doStitch() {
      ArrayList var1 = Lists.newArrayList(this.setStitchHolders);
      var1.sort(COMPARATOR_HOLDER);

      for (Л_ var3 : var1) {
         if (!this.allocateSlot(var3)) {
            throw new ДВ(
               var3.spriteInfo,
               var1.stream().map(var0 -> var0.spriteInfo).collect(ImmutableList.toImmutableList()),
               this.currentWidth,
               this.currentHeight,
               this.maxWidth,
               this.maxHeight
            );
         }
      }

      this.currentWidth = УХ.smallestEncompassingPowerOfTwo(this.currentWidth);
      this.currentHeight = УХ.smallestEncompassingPowerOfTwo(this.currentHeight);
   }

   public void getStitchSlots(чЯ var1) {
      for (西а var3 : this.stitchSlots) {
         var3.getAllStitchSlots(var2 -> {
            Л_ var3x = var2.getStitchHolder();
            2Ч var4 = var3x.spriteInfo;
            var1.load(var4, this.currentWidth, this.currentHeight, var2.getOriginX(), var2.getOriginY());
         });
      }
   }

   private boolean allocateSlot(Л_ var1) {
      for (西а var3 : this.stitchSlots) {
         if (var3.addSlot(var1)) {
            return true;
         }
      }

      return this.expandAndAllocateSlot(var1);
   }

   private static int getMipmapDimension(int var0, int var1) {
      return (var0 >> var1) + ((var0 & (1 << var1) - 1) == 0 ? 0 : 1) << var1;
   }

   public int getCurrentHeight() {
      return this.currentHeight;
   }

   private boolean expandAndAllocateSlot(Л_ var1) {
      int var2 = УХ.smallestEncompassingPowerOfTwo(this.currentWidth);
      int var3 = УХ.smallestEncompassingPowerOfTwo(this.currentHeight);
      int var4 = УХ.smallestEncompassingPowerOfTwo(this.currentWidth + var1.width);
      int var5 = УХ.smallestEncompassingPowerOfTwo(this.currentHeight + var1.height);
      boolean var6 = var4 <= this.maxWidth;
      boolean var7 = var5 <= this.maxHeight;
      if (!var6 && !var7) {
         return false;
      } else {
         int var8 = MathUtil2.method9716(this.currentHeight);
         boolean var9 = var6 && var4 <= 2 * var8;
         if (this.currentWidth == 0 && this.currentHeight == 0) {
            var9 = true;
         }

         西а var10;
         if (var9) {
            if (this.currentHeight == 0) {
               this.currentHeight = var1.height;
            }

            var10 = new 西а(this.currentWidth, 0, var1.width, this.currentHeight);
            this.currentWidth = this.currentWidth + var1.width;
         } else {
            var10 = new 西а(0, this.currentHeight, this.currentWidth, var1.height);
            this.currentHeight = this.currentHeight + var1.height;
         }

         var10.addSlot(var1);
         this.stitchSlots.add(var10);
         return true;
      }
   }
}
