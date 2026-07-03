package sg;

import java.lang.constant.Constable;

public enum 9O$西 implements Constable, Comparable {
   static 9O$西[] $VALUES = new 9O$西[]{9O$西.THIS, 9O$西.KILLER, 9O$西.DIRECT_KILLER, 9O$西.KILLER_PLAYER};
   String targetType;
   Юй parameter;
   9O$西 THIS;
   9O$西 KILLER;
   9O$西 DIRECT_KILLER;
   9O$西 KILLER_PLAYER;

   private _O$西/* $VF was: 9O$西*/(String var3, Юй var4) {
      this.targetType = var3;
      this.parameter = var4;
   }

   public Юй getParameter() {
      return this.parameter;
   }

   public static 9O$西 fromString(String var0) {
      for (9O$西 var4 : values()) {
         if (var4.targetType.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException("Invalid entity target " + var0);
   }

   public static void _ж/* $VF was: 8ж*/() {
      THIS = new 9O$西("this", 西т.THIS_ENTITY);
      KILLER = new 9O$西("killer", 西т.KILLER_ENTITY);
      DIRECT_KILLER = new 9O$西("direct_killer", 西т.DIRECT_KILLER_ENTITY);
      KILLER_PLAYER = new 9O$西("killer_player", 西т.LAST_DAMAGE_PLAYER);
      $VALUES = $values();
   }
}
