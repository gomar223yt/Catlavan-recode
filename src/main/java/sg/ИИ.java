package sg;

import com.mojang.serialization.Codec;
import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public enum ИИ implements Constable, Comparable, НO {
   ИИ[] $VALUES;
   String name;
   static Map BY_NAME;
   ИИ WARM;
   ИИ COLD;
   Codec field_236998_c_;

   private ИИ(String var3) {
      this.name = var3;
   }

   public String getName() {
      return this.name;
   }

   public static ИИ getType(String var0) {
      return (ИИ)BY_NAME.get(var0);
   }

   @Override
   public String getString() {
      return this.name;
   }

   public static void _I/* $VF was: 6I*/() {
      WARM = new ИИ("warm");
      COLD = new ИИ("cold");
      $VALUES = $values();
      field_236998_c_ = НO.createEnumCodec(ИИ::values, ИИ::getType);
      BY_NAME = Arrays.stream(values()).collect(Collectors.toMap(ИИ::getName, var0 -> (ИИ)var0));
   }
}
