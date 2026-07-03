package sg;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;

public class н弟 implements lЫ {
   ЯЫ dealt;
   ЯЫ taken;
   иЩ sourceEntity;
   Boolean blocked;
   СЕ type;
   static н弟 ANY;

   public н弟() {
      this.dealt = ЯЫ.UNBOUNDED;
      this.taken = ЯЫ.UNBOUNDED;
      this.sourceEntity = иЩ.ANY;
      this.blocked = null;
      this.type = СЕ.ANY;
   }

   public JsonElement serialize() {
      if (this == ANY) {
         return JsonNull.INSTANCE;
      } else {
         JsonObject var1 = new JsonObject();
         var1.add("dealt", this.dealt.serialize());
         var1.add("taken", this.taken.serialize());
         var1.add("source_entity", this.sourceEntity.serialize());
         var1.add("type", this.type.serialize());
         if (this.blocked != null) {
            var1.addProperty("blocked", this.blocked);
         }

         return var1;
      }
   }

   public н弟(ЯЫ var1, ЯЫ var2, иЩ var3, Boolean var4, СЕ var5) {
      this.dealt = var1;
      this.taken = var2;
      this.sourceEntity = var3;
      this.blocked = var4;
      this.type = var5;
   }

   public boolean test(ГЕ var1, ЪЭ var2, float var3, float var4, boolean var5) {
      if (this == ANY) {
         return true;
      } else if (!this.dealt.test(var3)) {
         return false;
      } else if (!this.taken.test(var4)) {
         return false;
      } else if (!this.sourceEntity.test(var1, var2.getTrueSource())) {
         return false;
      } else {
         return this.blocked != null && this.blocked != var5 ? false : this.type.test(var1, var2);
      }
   }

   public static void Ък() {
      ANY = 8л.create().build();
   }

   public static н弟 deserialize(JsonElement var0) {
      if (var0 != null && !var0.isJsonNull()) {
         JsonObject var1 = 必Ь.getJsonObject(var0, "damage");
         ЯЫ var2 = ЯЫ.fromJson(var1.get("dealt"));
         ЯЫ var3 = ЯЫ.fromJson(var1.get("taken"));
         Boolean var4 = var1.has("blocked") ? 必Ь.getBoolean(var1, "blocked") : null;
         иЩ var5 = иЩ.deserialize(var1.get("source_entity"));
         СЕ var6 = СЕ.deserialize(var1.get("type"));
         return new н弟(var2, var3, var5, var4, var6);
      } else {
         return ANY;
      }
   }
}
