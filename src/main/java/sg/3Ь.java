package sg;

import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.constant.Constable;

public enum 3Ь implements Constable, Comparable, аы, ЭТ, ът, ри {
   3Ь[] $VALUES;
   IntSet field_242943_c;
   IntSet field_242942_b;
   3Ь INSTANCE;

   @Override
   public int apply(弟Ы var1, int var2, int var3, int var4, int var5, int var6) {
      if (var6 == 14) {
         if (ХЛ.isShallowOcean(var2) || ХЛ.isShallowOcean(var3) || ХЛ.isShallowOcean(var4) || ХЛ.isShallowOcean(var5)) {
            return 15;
         }
      } else if (field_242943_c.contains(var6)) {
         if (!isJungleCompatible(var2) || !isJungleCompatible(var3) || !isJungleCompatible(var4) || !isJungleCompatible(var5)) {
            return 23;
         }

         if (ХЛ.isOcean(var2) || ХЛ.isOcean(var3) || ХЛ.isOcean(var4) || ХЛ.isOcean(var5)) {
            return 16;
         }
      } else if (var6 != 3 && var6 != 34 && var6 != 20) {
         if (field_242942_b.contains(var6)) {
            if (!ХЛ.isOcean(var6) && (ХЛ.isOcean(var2) || ХЛ.isOcean(var3) || ХЛ.isOcean(var4) || ХЛ.isOcean(var5))) {
               return 26;
            }
         } else if (var6 != 37 && var6 != 38) {
            if (!ХЛ.isOcean(var6) && var6 != 7 && var6 != 6 && (ХЛ.isOcean(var2) || ХЛ.isOcean(var3) || ХЛ.isOcean(var4) || ХЛ.isOcean(var5))) {
               return 16;
            }
         } else if (!ХЛ.isOcean(var2)
            && !ХЛ.isOcean(var3)
            && !ХЛ.isOcean(var4)
            && !ХЛ.isOcean(var5)
            && (!this.isMesa(var2) || !this.isMesa(var3) || !this.isMesa(var4) || !this.isMesa(var5))) {
            return 2;
         }
      } else if (!ХЛ.isOcean(var6) && (ХЛ.isOcean(var2) || ХЛ.isOcean(var3) || ХЛ.isOcean(var4) || ХЛ.isOcean(var5))) {
         return 25;
      }

      return var6;
   }

   private static boolean isJungleCompatible(int var0) {
      return field_242943_c.contains(var0) || var0 == 4 || var0 == 5 || ХЛ.isOcean(var0);
   }

   private boolean isMesa(int var1) {
      return var1 == 37 || var1 == 38 || var1 == 39 || var1 == 165 || var1 == 166 || var1 == 167;
   }

   public static void Эъ() {
      INSTANCE = new 3Ь();
      $VALUES = $values();
      field_242942_b = new IntOpenHashSet(new int[]{26, 11, 12, 13, 140, 30, 31, 158, 10});
      field_242943_c = new IntOpenHashSet(new int[]{168, 169, 21, 22, 23, 149, 151});
   }
}
