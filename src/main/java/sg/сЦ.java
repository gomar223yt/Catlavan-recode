package sg;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.LoadingCache;
import java.util.function.Predicate;
import sg.сЦ.西;

public class сЦ implements Runnable {
   int palmLength;
   int thumbLength;
   Predicate[][][] blockMatches;
   int fingerLength;

   public int getPalmLength() {
      return this.palmLength;
   }

   public static LoadingCache createLoadingCache(да var0, boolean var1) {
      return CacheBuilder.newBuilder().build(new sg.сЦ.ф(var0, var1));
   }

   public int getThumbLength() {
      return this.thumbLength;
   }

   public сЦ(Predicate[][][] var1) {
      this.blockMatches = var1;
      this.fingerLength = var1.length;
      if (this.fingerLength > 0) {
         this.thumbLength = var1[0].length;
         if (this.thumbLength > 0) {
            this.palmLength = var1[0][0].length;
         } else {
            this.palmLength = 0;
         }
      } else {
         this.thumbLength = 0;
         this.palmLength = 0;
      }
   }

   private 西 checkPatternAt(цМ var1, 弟l var2, 弟l var3, LoadingCache var4) {
      for (int var5 = 0; var5 < this.palmLength; var5++) {
         for (int var6 = 0; var6 < this.thumbLength; var6++) {
            for (int var7 = 0; var7 < this.fingerLength; var7++) {
               if (!this.blockMatches[var7][var6][var5].test((ъМ)var4.getUnchecked(translateOffset(var1, var2, var3, var5, var6, var7)))) {
                  return null;
               }
            }
         }
      }

      return new 西(var1, var2, var3, var4, this.palmLength, this.thumbLength, this.fingerLength);
   }

   protected static цМ translateOffset(цМ var0, 弟l var1, 弟l var2, int var3, int var4, int var5) {
      if (var1 != var2 && var1 != var2.getOpposite()) {
         3й var6 = new 3й(var1.getXOffset(), var1.getYOffset(), var1.getZOffset());
         3й var7 = new 3й(var2.getXOffset(), var2.getYOffset(), var2.getZOffset());
         3й var8 = var6.crossProduct(var7);
         return var0.add(
            var7.getX() * -var4 + var8.getX() * var3 + var6.getX() * var5,
            var7.getY() * -var4 + var8.getY() * var3 + var6.getY() * var5,
            var7.getZ() * -var4 + var8.getZ() * var3 + var6.getZ() * var5
         );
      } else {
         throw new IllegalArgumentException("Invalid forwards & up combination");
      }
   }

   public 西 match(да var1, цМ var2) {
      LoadingCache var3 = createLoadingCache(var1, false);
      int var4 = Math.max(Math.max(this.palmLength, this.thumbLength), this.fingerLength);

      for (цМ var6 : цМ.getAllInBoxMutable(var2, var2.add(var4 - 1, var4 - 1, var4 - 1))) {
         for (弟l var10 : 弟l.values()) {
            for (弟l var14 : 弟l.values()) {
               if (var14 != var10 && var14 != var10.getOpposite()) {
                  西 var15 = this.checkPatternAt(var6, var10, var14, var3);
                  if (var15 != null) {
                     return var15;
                  }
               }
            }
         }
      }

      return null;
   }

   public int getFingerLength() {
      return this.fingerLength;
   }
}
