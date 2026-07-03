package sg;

import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public enum 0衣 implements Constable, Comparable {
   0衣[] $VALUES;
   String sessionType;
   static Map SESSION_TYPES;
   0衣 LEGACY;
   0衣 MOJANG;

   private _衣/* $VF was: 0衣*/(String var3) {
      this.sessionType = var3;
   }

   public static 0衣 setSessionType(String var0) {
      return (0衣)SESSION_TYPES.get(var0.toLowerCase(Locale.ROOT));
   }

   public static void Яс() {
      LEGACY = new 0衣("legacy");
      MOJANG = new 0衣("mojang");
      $VALUES = $values();
      SESSION_TYPES = Arrays.stream(values()).collect(Collectors.toMap(var0 -> var0.sessionType, Function.identity()));
   }
}
