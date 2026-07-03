package sg;

import java.lang.constant.Constable;

public enum Ъ7 implements Constable, Comparable {
   static Ъ7[] $VALUES = new Ъ7[]{Ъ7.TEXTURE_1D, Ъ7.TEXTURE_2D, Ъ7.TEXTURE_3D, Ъ7.TEXTURE_RECTANGLE};
   int йж;
   Ъ7 TEXTURE_1D;
   Ъ7 TEXTURE_2D;
   Ъ7 TEXTURE_3D;
   Ъ7 TEXTURE_RECTANGLE;

   private Ъ7(int var3) {
      this.йж = var3;
   }

   public int и衣() {
      return this.йж;
   }

   public static void и必В() {
      TEXTURE_1D = new Ъ7(3552);
      TEXTURE_2D = new Ъ7(3553);
      TEXTURE_3D = new Ъ7(32879);
      TEXTURE_RECTANGLE = new Ъ7(34037);
      $VALUES = $values();
   }
}
