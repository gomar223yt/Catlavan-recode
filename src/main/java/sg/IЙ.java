package sg;

import java.lang.constant.Constable;

public enum IЙ implements Constable, Comparable, аы, ът {
   IЙ[] $VALUES;
   IЙ NORMAL;
   IЙ FUZZY;

   @Override
   public int getOffsetX(int var1) {
      return var1 >> 1;
   }

   @Override
   public int getOffsetZ(int var1) {
      return var1 >> 1;
   }

   @Override
   public int apply(мп var1, 9ч var2, int var3, int var4) {
      int var5 = var2.getValue(this.getOffsetX(var3), this.getOffsetZ(var4));
      var1.setPosition((long)(var3 >> 1 << 1), (long)(var4 >> 1 << 1));
      int var6 = var3 & 1;
      int var7 = var4 & 1;
      if (var6 == 0 && var7 == 0) {
         return var5;
      } else {
         int var8 = var2.getValue(this.getOffsetX(var3), this.getOffsetZ(var4 + 1));
         int var9 = var1.pickRandom(var5, var8);
         if (var6 == 0 && var7 == 1) {
            return var9;
         } else {
            int var10 = var2.getValue(this.getOffsetX(var3 + 1), this.getOffsetZ(var4));
            int var11 = var1.pickRandom(var5, var10);
            if (var6 == 1 && var7 == 0) {
               return var11;
            } else {
               int var12 = var2.getValue(this.getOffsetX(var3 + 1), this.getOffsetZ(var4 + 1));
               return this.pickZoomed(var1, var5, var10, var8, var12);
            }
         }
      }
   }

   protected int pickZoomed(мп var1, int var2, int var3, int var4, int var5) {
      if (var3 == var4 && var4 == var5) {
         return var3;
      } else if (var2 == var3 && var2 == var4) {
         return var2;
      } else if (var2 == var3 && var2 == var5) {
         return var2;
      } else if (var2 == var4 && var2 == var5) {
         return var2;
      } else if (var2 == var3 && var4 != var5) {
         return var2;
      } else if (var2 == var4 && var3 != var5) {
         return var2;
      } else if (var2 == var5 && var3 != var4) {
         return var2;
      } else if (var3 == var4 && var2 != var5) {
         return var3;
      } else if (var3 == var5 && var2 != var4) {
         return var3;
      } else {
         return var4 == var5 && var2 != var3 ? var4 : var1.pickRandom(var2, var3, var4, var5);
      }
   }

   public static void lВж() {
      NORMAL = new IЙ();
      FUZZY = new ШЕ();
      $VALUES = $values();
   }
}
