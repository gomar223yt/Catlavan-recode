package sg;

import java.lang.constant.Constable;

public enum Тц$И implements Constable, Comparable {
   static Тц$И[] $VALUES = new Тц$И[]{Тц$И.INACCESSIBLE, Тц$И.BORDER, Тц$И.TICKING, Тц$И.ENTITY_TICKING};
   Тц$И INACCESSIBLE;
   Тц$И BORDER;
   Тц$И TICKING;
   Тц$И ENTITY_TICKING;

   public boolean isAtLeast(Тц$И var1) {
      return this.ordinal() >= var1.ordinal();
   }

   public static void тц() {
      INACCESSIBLE = new Тц$И();
      BORDER = new Тц$И();
      TICKING = new Тц$И();
      ENTITY_TICKING = new Тц$И();
      $VALUES = $values();
   }
}
