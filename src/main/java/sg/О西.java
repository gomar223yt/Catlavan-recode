package sg;

import com.google.common.collect.Maps;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class О西 {
   static О西 ANY;
   Map effects;

   public boolean test(Map var1) {
      if (this == ANY) {
         return true;
      } else {
         for (Entry var3 : this.effects.entrySet()) {
            хЛ var4 = (хЛ)var1.get(var3.getKey());
            if (!((Аи)var3.getValue()).test(var4)) {
               return false;
            }
         }

         return true;
      }
   }

   public static О西 deserialize(JsonElement var0) {
      if (var0 != null && !var0.isJsonNull()) {
         JsonObject var1 = 必Ь.getJsonObject(var0, "effects");
         LinkedHashMap var2 = Maps.newLinkedHashMap();

         for (Entry var4 : var1.entrySet()) {
            до var5 = new до((String)var4.getKey());
            lЭ var6 = (lЭ)2У.EFFECTS.getOptional(var5).orElseThrow(() -> new JsonSyntaxException("Unknown effect '" + var5 + "'"));
            Аи var7 = Аи.deserialize(必Ь.getJsonObject((JsonElement)var4.getValue(), (String)var4.getKey()));
            var2.put(var6, var7);
         }

         return new О西(var2);
      } else {
         return ANY;
      }
   }

   public boolean test(ск var1) {
      return this == ANY ? true : this.test(var1.getActivePotionMap());
   }

   public JsonElement serialize() {
      if (this == ANY) {
         return JsonNull.INSTANCE;
      } else {
         JsonObject var1 = new JsonObject();

         for (Entry var3 : this.effects.entrySet()) {
            var1.add(2У.EFFECTS.getKey((lЭ)var3.getKey()).toString(), ((Аи)var3.getValue()).serialize());
         }

         return var1;
      }
   }

   public static О西 any() {
      return new О西(Maps.newLinkedHashMap());
   }

   public boolean test(ЪЮ var1) {
      if (this == ANY) {
         return true;
      } else {
         return var1 instanceof ск ? this.test(((ск)var1).getActivePotionMap()) : false;
      }
   }

   public О西 addEffect(lЭ var1) {
      this.effects.put(var1, new Аи());
      return this;
   }

   public static void Ъй() {
      ANY = new О西(Collections.emptyMap());
   }

   public О西(Map var1) {
      this.effects = var1;
   }
}
