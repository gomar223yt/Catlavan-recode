package sg;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;

public class ФЮ {
   Boolean onFire;
   Boolean sneaking;
   Boolean sprinting;
   Boolean swimming;
   Boolean baby;
   static ФЮ ALWAYS_TRUE;

   public ФЮ(Boolean var1, Boolean var2, Boolean var3, Boolean var4, Boolean var5) {
      this.onFire = var1;
      this.sneaking = var2;
      this.sprinting = var3;
      this.swimming = var4;
      this.baby = var5;
   }

   public JsonElement serialize() {
      if (this == ALWAYS_TRUE) {
         return JsonNull.INSTANCE;
      } else {
         JsonObject var1 = new JsonObject();
         this.putBoolean(var1, "is_on_fire", this.onFire);
         this.putBoolean(var1, "is_sneaking", this.sneaking);
         this.putBoolean(var1, "is_sprinting", this.sprinting);
         this.putBoolean(var1, "is_swimming", this.swimming);
         this.putBoolean(var1, "is_baby", this.baby);
         return var1;
      }
   }

   public static void е5() {
      ALWAYS_TRUE = new дА().build();
   }

   public static ФЮ deserialize(JsonElement var0) {
      if (var0 != null && !var0.isJsonNull()) {
         JsonObject var1 = 必Ь.getJsonObject(var0, "entity flags");
         Boolean var2 = getBoolean(var1, "is_on_fire");
         Boolean var3 = getBoolean(var1, "is_sneaking");
         Boolean var4 = getBoolean(var1, "is_sprinting");
         Boolean var5 = getBoolean(var1, "is_swimming");
         Boolean var6 = getBoolean(var1, "is_baby");
         return new ФЮ(var2, var3, var4, var5, var6);
      } else {
         return ALWAYS_TRUE;
      }
   }

   private static Boolean getBoolean(JsonObject var0, String var1) {
      return var0.has(var1) ? 必Ь.getBoolean(var0, var1) : null;
   }

   private void putBoolean(JsonObject var1, String var2, Boolean var3) {
      if (var3 != null) {
         var1.addProperty(var2, var3);
      }
   }

   public boolean test(ЪЮ var1) {
      if (this.onFire != null && var1.isBurning() != this.onFire) {
         return false;
      } else if (this.sneaking != null && var1.isCrouching() != this.sneaking) {
         return false;
      } else if (this.sprinting != null && var1.isSprinting() != this.sprinting) {
         return false;
      } else {
         return this.swimming != null && var1.isSwimming() != this.swimming
            ? false
            : this.baby == null || !(var1 instanceof ск) || ((ск)var1).isChild() == this.baby;
      }
   }
}
