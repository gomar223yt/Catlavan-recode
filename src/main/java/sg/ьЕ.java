package sg;

import java.lang.constant.Constable;

public enum ьЕ implements Constable, Comparable {
   ьЕ[] $VALUES;
   ьЕ SKELETON;
   ьЕ WITHER_SKELETON;
   ьЕ PLAYER;
   ьЕ ZOMBIE;
   ьЕ CREEPER;
   ьЕ DRAGON;

   public static void ДЙ() {
      SKELETON = new ьЕ();
      WITHER_SKELETON = new ьЕ();
      PLAYER = new ьЕ();
      ZOMBIE = new ьЕ();
      CREEPER = new ьЕ();
      DRAGON = new ьЕ();
      $VALUES = $values();
   }
}
