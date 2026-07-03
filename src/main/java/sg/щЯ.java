package sg;

import java.util.List;

public interface щЯ extends Ж弟, Ъ0 {
   static мЕ dyeItem(мЕ var0, List var1) {
      мЕ var2 = мЕ.EMPTY;
      int[] var3 = new int[3];
      int var4 = 0;
      int var5 = 0;
      щЯ var6 = null;
      ф9 var7 = var0.getItem();
      if (var7 instanceof щЯ) {
         var6 = (щЯ)var7;
         var2 = var0.copy();
         var2.setCount(1);
         if (var6.hasColor(var0)) {
            int var8 = var6.getColor(var2);
            float var9 = (float)(var8 >> 16 & 0xFF) / 255.0F;
            float var10 = (float)(var8 >> 8 & 0xFF) / 255.0F;
            float var11 = (float)(var8 & 0xFF) / 255.0F;
            var4 = (int)((float)var4 + Math.max(var9, Math.max(var10, var11)) * 255.0F);
            var3[0] = (int)((float)var3[0] + var9 * 255.0F);
            var3[1] = (int)((float)var3[1] + var10 * 255.0F);
            var3[2] = (int)((float)var3[2] + var11 * 255.0F);
            var5++;
         }

         for (П弟 var17 : var1) {
            float[] var20 = var17.getDyeColor().getColorComponentValues();
            int var23 = (int)(var20[0] * 255.0F);
            int var12 = (int)(var20[1] * 255.0F);
            int var13 = (int)(var20[2] * 255.0F);
            var4 += Math.max(var23, Math.max(var12, var13));
            var3[0] += var23;
            var3[1] += var12;
            var3[2] += var13;
            var5++;
         }
      }

      if (var6 == null) {
         return мЕ.EMPTY;
      } else {
         int var15 = var3[0] / var5;
         int var18 = var3[1] / var5;
         int var21 = var3[2] / var5;
         float var24 = (float)var4 / (float)var5;
         float var25 = (float)Math.max(var15, Math.max(var18, var21));
         var15 = (int)((float)var15 * var24 / var25);
         var18 = (int)((float)var18 * var24 / var25);
         var21 = (int)((float)var21 * var24 / var25);
         int var26 = (var15 << 8) + var18;
         var26 = (var26 << 8) + var21;
         var6.setColor(var2, var26);
         return var2;
      }
   }

   default boolean hasColor(мЕ var1) {
      ЛЛ var2 = var1.getChildTag("display");
      return var2 != null && var2.contains("color", 99);
   }

   default void removeColor(мЕ var1) {
      ЛЛ var2 = var1.getChildTag("display");
      if (var2 != null && var2.contains("color")) {
         var2.remove("color");
      }
   }

   default int getColor(мЕ var1) {
      ЛЛ var2 = var1.getChildTag("display");
      return var2 != null && var2.contains("color", 99) ? var2.getInt("color") : 10511680;
   }

   default void setColor(мЕ var1, int var2) {
      var1.getOrCreateChildTag("display").putInt("color", var2);
   }
}
