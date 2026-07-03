package sg;

import java.lang.constant.Constable;

public enum РИ implements Constable, Comparable, НO {
   static РИ[] $VALUES = new РИ[]{РИ.HEAD, РИ.FOOT};
   String name;
   РИ HEAD;
   РИ FOOT;

   private РИ(String var3) {
      this.name = var3;
   }

   @Override
   public String toString() {
      return this.name;
   }

   @Override
   public String getString() {
      return this.name;
   }

   public static void ддЫ() {
      HEAD = new РИ("head");
      FOOT = new РИ("foot");
      $VALUES = $values();
   }
}
