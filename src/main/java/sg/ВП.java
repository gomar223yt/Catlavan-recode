package sg;

import com.google.common.collect.Maps;
import com.google.gson.JsonObject;
import java.lang.constant.Constable;
import java.util.Map;
import java.util.function.Function;

public enum ВП implements Constable, Comparable {
   ВП[] $VALUES;
   String name;
   Function factoryDeserializer;
   static Map TYPES_BY_NAME;
   ВП BITMAP;
   ВП TTF;
   ВП LEGACY_UNICODE;

   private ВП(String var3, Function var4) {
      this.name = var3;
      this.factoryDeserializer = var4;
   }

   public static ВП byName(String var0) {
      ВП var1 = (ВП)TYPES_BY_NAME.get(var0);
      if (var1 == null) {
         throw new IllegalArgumentException("Invalid type: " + var0);
      } else {
         return var1;
      }
   }

   public си getFactory(JsonObject var1) {
      return (си)this.factoryDeserializer.apply(var1);
   }

   public static void lз() {
      BITMAP = new ВП("bitmap", 2必::deserialize);
      TTF = new ВП("ttf", жы::deserialize);
      LEGACY_UNICODE = new ВП("legacy_unicode", ЖЙ::deserialize);
      $VALUES = $values();
      TYPES_BY_NAME = (Map)诶У.make(Maps.newHashMap(), var0 -> {
         for (ВП var4 : values()) {
            var0.put(var4.name, var4);
         }
      });
   }
}
