package sg;

import com.google.common.collect.Lists;

public final class йБ extends Фн implements э2, AutoCloseable {
   static х_ dynamicTexture;
   static 0з IMAGE;
   static до LOCATION;
   static 2Ч spriteInfo;

   public static х_ getDynamicTexture() {
      if (dynamicTexture == null) {
         dynamicTexture = new х_((Н3)IMAGE.getValue());
         西ж.getInstance().getTextureManager().loadTexture(LOCATION, dynamicTexture);
      }

      return dynamicTexture;
   }

   private static Н3 makeMissingImage(int var0, int var1) {
      int var2 = var0 / 2;
      int var3 = var1 / 2;
      Н3 var4 = new Н3(var0, var1, false);
      int var5 = -16777216;
      int var6 = -524040;

      for (int var7 = 0; var7 < var1; var7++) {
         for (int var8 = 0; var8 < var0; var8++) {
            if (var7 < var3 ^ var8 < var2) {
               var4.setPixelRGBA(var8, var7, var6);
            } else {
               var4.setPixelRGBA(var8, var7, var5);
            }
         }
      }

      return var4;
   }

   public йБ(ХЕ var1, 2Ч var2, int var3, int var4, int var5, int var6, int var7) {
      super(var1, var2, var3, var4, var5, var6, var7, makeMissingImage(var2.getSpriteWidth(), var2.getSpriteHeight()));
   }

   private йБ(ХЕ var1, int var2, int var3, int var4, int var5, int var6) {
      super(var1, spriteInfo, var2, var3, var4, var5, var6, (Н3)IMAGE.getValue());
   }

   public static йБ create(ХЕ var0, int var1, int var2, int var3, int var4, int var5) {
      return new йБ(var0, var1, var2, var3, var4, var5);
   }

   public static 2Ч getSpriteInfo() {
      return spriteInfo;
   }

   public static до getLocation() {
      return LOCATION;
   }

   @Override
   public void close() {
      super.close();
   }

   public static void I8() {
      LOCATION = new до("missingno");
      IMAGE = new 0з(() -> {
         Н3 var0 = new Н3(16, 16, false);
         int var1 = -16777216;
         int var2 = -524040;

         for (int var3 = 0; var3 < 16; var3++) {
            for (int var4 = 0; var4 < 16; var4++) {
               if (var3 < 8 ^ var4 < 8) {
                  var0.setPixelRGBA(var4, var3, -524040);
               } else {
                  var0.setPixelRGBA(var4, var3, -16777216);
               }
            }
         }

         var0.untrack();
         return var0;
      });
      spriteInfo = new 2Ч(LOCATION, 16, 16, new ТГ(Lists.newArrayList(new Ух[]{new Ух(0, -1)}), 16, 16, 1, false));
   }
}
