package sg;

import java.lang.constant.Constable;

public enum Пь implements Constable, Comparable {
   Пь[] $VALUES;
   String localeString;
   Пь PLAYER;
   Пь MOBS;
   Пь SPAWNING;
   Пь DROPS;
   Пь UPDATES;
   Пь CHAT;
   Пь MISC;

   private Пь(String var3) {
      this.localeString = var3;
   }

   public String getLocaleString() {
      return this.localeString;
   }

   public static void 衣Р() {
      PLAYER = new Пь("gamerule.category.player");
      MOBS = new Пь("gamerule.category.mobs");
      SPAWNING = new Пь("gamerule.category.spawning");
      DROPS = new Пь("gamerule.category.drops");
      UPDATES = new Пь("gamerule.category.updates");
      CHAT = new Пь("gamerule.category.chat");
      MISC = new Пь("gamerule.category.misc");
      $VALUES = $values();
   }
}
