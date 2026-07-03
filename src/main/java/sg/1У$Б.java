package sg;

import com.mojang.serialization.Codec;
import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public enum 1У$Б implements Constable, Comparable, НO {
   1У$Б[] $VALUES;
   String name;
   static Map NAME_TO_MODIFIER_MAP;
   1У$Б NONE;
   1У$Б FROZEN;
   Codec CODEC;

   public abstract float getTemperatureAtPosition(цМ var1, float var2);

   private _У$Б/* $VF was: 1У$Б*/(String var3) {
      this.name = var3;
   }

   public String getName() {
      return this.name;
   }

   @Override
   public String getString() {
      return this.name;
   }

   public static 1У$Б byName(String var0) {
      return (1У$Б)NAME_TO_MODIFIER_MAP.get(var0);
   }

   public static void эI() {
      NONE = new 1У$ж("none");
      FROZEN = new 1У$ф("frozen");
      $VALUES = $values();
      CODEC = НO.createEnumCodec(1У$Б::values, 1У$Б::byName);
      NAME_TO_MODIFIER_MAP = Arrays.stream(values()).collect(Collectors.toMap(1У$Б::getName, var0 -> (1У$Б)var0));
   }
}
