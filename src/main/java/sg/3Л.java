package sg;

import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Comparator;

public enum 3Л implements Constable, Comparable {
   3Л[] $VALUES;
   int id;
   String resourceKey;
   3Л[] BY_ID;
   3Л ALL;
   3Л DECREASED;
   3Л MINIMAL;

   private _Л/* $VF was: 3Л*/(int var3, String var4) {
      this.id = var3;
      this.resourceKey = var4;
   }

   public String getResourceKey() {
      return this.resourceKey;
   }

   public int getId() {
      return this.id;
   }

   public static 3Л byId(int var0) {
      return BY_ID[УХ.normalizeAngle(var0, BY_ID.length)];
   }

   public static void _З/* $VF was: 6З*/() {
      ALL = new 3Л(0, "options.particles.all");
      DECREASED = new 3Л(1, "options.particles.decreased");
      MINIMAL = new 3Л(2, "options.particles.minimal");
      $VALUES = $values();
      BY_ID = Arrays.stream(values()).sorted(Comparator.comparingInt(3Л::getId)).toArray(3Л[]::new);
   }
}
