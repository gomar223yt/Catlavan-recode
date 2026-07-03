package sg;

import java.lang.constant.Constable;

public enum Рр implements Constable, Comparable {
   static Рр[] $VALUES = new Рр[]{Рр.NONE, Рр.SHADOW, Рр.SHADOWCOMP, Рр.PREPARE, Рр.GBUFFERS, Рр.DEFERRED, Рр.COMPOSITE};
   String ыЮ;
   Рр SHADOWCOMP;
   Рр PREPARE;
   Рр DEFERRED;
   Рр COMPOSITE;
   Рр SHADOW;
   Рр NONE;
   Рр GBUFFERS;

   private Рр(String var3) {
      this.ыЮ = var3;
   }

   public String 西в() {
      return this.ыЮ;
   }

   public boolean еП() {
      return this == SHADOWCOMP || this == PREPARE || this == DEFERRED || this == COMPOSITE;
   }

   public boolean ею() {
      return this == PREPARE || this == DEFERRED || this == COMPOSITE;
   }

   public boolean еб() {
      return this == SHADOW || this == SHADOWCOMP;
   }

   public static void 西еO() {
      NONE = new Рр("");
      SHADOW = new Рр("shadow");
      SHADOWCOMP = new Рр("shadowcomp");
      PREPARE = new Рр("prepare");
      GBUFFERS = new Рр("gbuffers");
      DEFERRED = new Рр("deferred");
      COMPOSITE = new Рр("composite");
      $VALUES = $values();
   }
}
