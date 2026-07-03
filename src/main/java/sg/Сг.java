package sg;

import java.lang.constant.Constable;

public enum Сг implements Constable, Comparable, Ъх, 1ж {
   Сг[] $VALUES;
   static Н3 NATIVE_IMAGE;
   Сг INSTANCE;

   public int getWidth() {
      return 5;
   }

   public int getHeight() {
      return 8;
   }

   @Override
   public float getAdvance() {
      return 6.0F;
   }

   public float getOversample() {
      return 1.0F;
   }

   public void uploadGlyph(int var1, int var2) {
      NATIVE_IMAGE.uploadTextureSub(0, var1, var2, false);
   }

   public boolean isColored() {
      return true;
   }

   public static void lА() {
      INSTANCE = new Сг();
      $VALUES = $values();
      NATIVE_IMAGE = (Н3)诶У.make(new Н3(Ю7.RGBA, 5, 8, false), var0 -> {
         for (int var1 = 0; var1 < 8; var1++) {
            for (int var2 = 0; var2 < 5; var2++) {
               boolean var3 = var2 == 0 || var2 + 1 == 5 || var1 == 0 || var1 + 1 == 8;
               var0.setPixelRGBA(var2, var1, var3 ? -1 : 0);
            }
         }

         var0.untrack();
      });
   }
}
