package sg;

import java.lang.constant.Constable;

public enum Ъ西 implements Constable, Comparable, аы, ът, ЭТ, бЩ {
   Ъ西[] $VALUES;
   Ъ西 INSTANCE;

   @Override
   public int apply(弟Ы var1, int var2, int var3, int var4, int var5, int var6) {
      if (!ХЛ.isShallowOcean(var6) || ХЛ.isShallowOcean(var5) && ХЛ.isShallowOcean(var4) && ХЛ.isShallowOcean(var2) && ХЛ.isShallowOcean(var3)) {
         if (!ХЛ.isShallowOcean(var6)
            && (ХЛ.isShallowOcean(var5) || ХЛ.isShallowOcean(var2) || ХЛ.isShallowOcean(var4) || ХЛ.isShallowOcean(var3))
            && var1.random(5) == 0) {
            if (ХЛ.isShallowOcean(var5)) {
               return var6 == 4 ? 4 : var5;
            }

            if (ХЛ.isShallowOcean(var2)) {
               return var6 == 4 ? 4 : var2;
            }

            if (ХЛ.isShallowOcean(var4)) {
               return var6 == 4 ? 4 : var4;
            }

            if (ХЛ.isShallowOcean(var3)) {
               return var6 == 4 ? 4 : var3;
            }
         }

         return var6;
      } else {
         int var7 = 1;
         int var8 = 1;
         if (!ХЛ.isShallowOcean(var5) && var1.random(var7++) == 0) {
            var8 = var5;
         }

         if (!ХЛ.isShallowOcean(var4) && var1.random(var7++) == 0) {
            var8 = var4;
         }

         if (!ХЛ.isShallowOcean(var2) && var1.random(var7++) == 0) {
            var8 = var2;
         }

         if (!ХЛ.isShallowOcean(var3) && var1.random(var7++) == 0) {
            var8 = var3;
         }

         if (var1.random(3) == 0) {
            return var8;
         } else {
            return var8 == 4 ? 4 : var6;
         }
      }
   }

   public static void щ西() {
      INSTANCE = new Ъ西();
      $VALUES = $values();
   }
}
