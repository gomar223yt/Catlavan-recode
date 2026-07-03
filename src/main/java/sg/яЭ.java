package sg;

import java.lang.constant.Constable;

public enum яЭ implements Constable, Comparable {
   static яЭ[] $VALUES = new яЭ[]{яЭ.THIS, яЭ.KILLER, яЭ.KILLER_PLAYER, яЭ.BLOCK_ENTITY};
   String name;
   Юй parameter;
   яЭ THIS;
   яЭ KILLER;
   яЭ KILLER_PLAYER;
   яЭ BLOCK_ENTITY;

   private яЭ(String var3, Юй var4) {
      this.name = var3;
      this.parameter = var4;
   }

   public static яЭ byName(String var0) {
      for (яЭ var4 : values()) {
         if (var4.name.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException("Invalid name source " + var0);
   }

   public static void lАз() {
      THIS = new яЭ("this", 西т.THIS_ENTITY);
      KILLER = new яЭ("killer", 西т.KILLER_ENTITY);
      KILLER_PLAYER = new яЭ("killer_player", 西т.LAST_DAMAGE_PLAYER);
      BLOCK_ENTITY = new яЭ("block_entity", 西т.BLOCK_ENTITY);
      $VALUES = $values();
   }
}
