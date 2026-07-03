package sg;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import java.util.function.Predicate;

public class СЕ implements Predicate, щй, _Ъ {
   static СЕ ANY;
   Boolean isProjectile;
   Boolean isExplosion;
   Boolean bypassesArmor;
   Boolean bypassesInvulnerability;
   Boolean bypassesMagic;
   Boolean isFire;
   Boolean isMagic;
   Boolean isLightning;
   иЩ directEntity;
   иЩ sourceEntity;

   private static Boolean optionalBoolean(JsonObject var0, String var1) {
      return var0.has(var1) ? 必Ь.getBoolean(var0, var1) : null;
   }

   public boolean test(Oм var1, Ды var2, ЪЭ var3) {
      if (this == ANY) {
         return true;
      } else if (this.isProjectile != null && this.isProjectile != var3.isProjectile()) {
         return false;
      } else if (this.isExplosion != null && this.isExplosion != var3.isExplosion()) {
         return false;
      } else if (this.bypassesArmor != null && this.bypassesArmor != var3.isUnblockable()) {
         return false;
      } else if (this.bypassesInvulnerability != null && this.bypassesInvulnerability != var3.canHarmInCreative()) {
         return false;
      } else if (this.bypassesMagic != null && this.bypassesMagic != var3.isDamageAbsolute()) {
         return false;
      } else if (this.isFire != null && this.isFire != var3.isFireDamage()) {
         return false;
      } else if (this.isMagic != null && this.isMagic != var3.isMagicDamage()) {
         return false;
      } else if (this.isLightning != null && this.isLightning != (var3 == ЪЭ.LIGHTNING_BOLT)) {
         return false;
      } else {
         return !this.directEntity.test(var1, var2, var3.getImmediateSource()) ? false : this.sourceEntity.test(var1, var2, var3.getTrueSource());
      }
   }

   public boolean test(ГЕ var1, ЪЭ var2) {
      return this.test(var1.getServerWorld(), var1.getPositionVec(), var2);
   }

   public static void дНя() {
      ANY = ОЬ.damageType().build();
   }

   private void addProperty(JsonObject var1, String var2, Boolean var3) {
      if (var3 != null) {
         var1.addProperty(var2, var3);
      }
   }

   public static СЕ deserialize(JsonElement var0) {
      if (var0 != null && !var0.isJsonNull()) {
         JsonObject var1 = 必Ь.getJsonObject(var0, "damage type");
         Boolean var2 = optionalBoolean(var1, "is_projectile");
         Boolean var3 = optionalBoolean(var1, "is_explosion");
         Boolean var4 = optionalBoolean(var1, "bypasses_armor");
         Boolean var5 = optionalBoolean(var1, "bypasses_invulnerability");
         Boolean var6 = optionalBoolean(var1, "bypasses_magic");
         Boolean var7 = optionalBoolean(var1, "is_fire");
         Boolean var8 = optionalBoolean(var1, "is_magic");
         Boolean var9 = optionalBoolean(var1, "is_lightning");
         иЩ var10 = иЩ.deserialize(var1.get("direct_entity"));
         иЩ var11 = иЩ.deserialize(var1.get("source_entity"));
         return new СЕ(var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
      } else {
         return ANY;
      }
   }

   public JsonElement serialize() {
      if (this == ANY) {
         return JsonNull.INSTANCE;
      } else {
         JsonObject var1 = new JsonObject();
         this.addProperty(var1, "is_projectile", this.isProjectile);
         this.addProperty(var1, "is_explosion", this.isExplosion);
         this.addProperty(var1, "bypasses_armor", this.bypassesArmor);
         this.addProperty(var1, "bypasses_invulnerability", this.bypassesInvulnerability);
         this.addProperty(var1, "bypasses_magic", this.bypassesMagic);
         this.addProperty(var1, "is_fire", this.isFire);
         this.addProperty(var1, "is_magic", this.isMagic);
         this.addProperty(var1, "is_lightning", this.isLightning);
         var1.add("direct_entity", this.directEntity.serialize());
         var1.add("source_entity", this.sourceEntity.serialize());
         return var1;
      }
   }

   public СЕ(Boolean var1, Boolean var2, Boolean var3, Boolean var4, Boolean var5, Boolean var6, Boolean var7, Boolean var8, иЩ var9, иЩ var10) {
      this.isProjectile = var1;
      this.isExplosion = var2;
      this.bypassesArmor = var3;
      this.bypassesInvulnerability = var4;
      this.bypassesMagic = var5;
      this.isFire = var6;
      this.isMagic = var7;
      this.isLightning = var8;
      this.directEntity = var9;
      this.sourceEntity = var10;
   }
}
