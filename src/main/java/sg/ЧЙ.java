package sg;

import java.lang.constant.Constable;

public enum ЧЙ implements Constable, Comparable {
   ЧЙ[] $VALUES;
   int Г2;
   ЧЙ LINEAR;
   ЧЙ EXP;
   ЧЙ EXP2;

   private ЧЙ(int var3) {
      this.Г2 = var3;
   }

   public static void Ха() {
      LINEAR = new ЧЙ(9729);
      EXP = new ЧЙ(2048);
      EXP2 = new ЧЙ(2049);
      $VALUES = $values();
   }
}
