package sg;

import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Comparator;

public enum Oщ implements Constable, Comparable {
   Oщ[] $VALUES;
   int id;
   щЖ field_238232_g_;
   Oщ[] BY_ID;
   Oщ OFF;
   Oщ ALL;
   Oщ CHAT;
   Oщ SYSTEM;

   private Oщ(int var3, String var4) {
      this.id = var3;
      this.field_238232_g_ = new йа(var4);
   }

   public int getId() {
      return this.id;
   }

   public щЖ func_238233_b_() {
      return this.field_238232_g_;
   }

   public static Oщ byId(int var0) {
      return BY_ID[УХ.normalizeAngle(var0, BY_ID.length)];
   }

   public static void _МЕ/* $VF was: 1МЕ*/() {
      OFF = new Oщ(0, "options.narrator.off");
      ALL = new Oщ(1, "options.narrator.all");
      CHAT = new Oщ(2, "options.narrator.chat");
      SYSTEM = new Oщ(3, "options.narrator.system");
      $VALUES = $values();
      BY_ID = Arrays.stream(values()).sorted(Comparator.comparingInt(Oщ::getId)).toArray(Oщ[]::new);
   }
}
