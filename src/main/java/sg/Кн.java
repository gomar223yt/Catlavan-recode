package sg;

import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Comparator;

public enum Кн implements Constable, Comparable {
   Кн[] $VALUES;
   int id;
   String resourceKey;
   Кн[] BY_ID;
   Кн OFF;
   Кн CROSSHAIR;
   Кн HOTBAR;

   private Кн(int var3, String var4) {
      this.id = var3;
      this.resourceKey = var4;
   }

   public int getId() {
      return this.id;
   }

   public String getResourceKey() {
      return this.resourceKey;
   }

   public static Кн byId(int var0) {
      return BY_ID[УХ.normalizeAngle(var0, BY_ID.length)];
   }

   public static void Тт() {
      OFF = new Кн(0, "options.off");
      CROSSHAIR = new Кн(1, "options.attack.crosshair");
      HOTBAR = new Кн(2, "options.attack.hotbar");
      $VALUES = $values();
      BY_ID = Arrays.stream(values()).sorted(Comparator.comparingInt(Кн::getId)).toArray(Кн[]::new);
   }
}
