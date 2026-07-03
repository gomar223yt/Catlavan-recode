package sg;

import com.mojang.serialization.Codec;
import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public enum 1У$Й implements Constable, Comparable, НO {
   1У$Й[] $VALUES;
   String name;
   static Map BY_NAME;
   1У$Й NONE;
   1У$Й RAIN;
   1У$Й SNOW;
   Codec CODEC;

   private _У$Й/* $VF was: 1У$Й*/(String var3) {
      this.name = var3;
   }

   public String getName() {
      return this.name;
   }

   public static 1У$Й getRainType(String var0) {
      return (1У$Й)BY_NAME.get(var0);
   }

   @Override
   public String getString() {
      return this.name;
   }

   public static void Ри() {
      NONE = new 1У$Й("none");
      RAIN = new 1У$Й("rain");
      SNOW = new 1У$Й("snow");
      $VALUES = $values();
      CODEC = НO.createEnumCodec(1У$Й::values, 1У$Й::getRainType);
      BY_NAME = Arrays.stream(values()).collect(Collectors.toMap(1У$Й::getName, var0 -> (1У$Й)var0));
   }
}
