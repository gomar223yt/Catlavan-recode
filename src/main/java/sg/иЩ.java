package sg;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;

public class иЩ {
   static иЩ ANY;
   ды type;
   щ4 distance;
   эя location;
   О西 effects;
   дО nbt;
   ФЮ flags;
   Ь弟 equipment;
   Цг player;
   Чы fishingCondition;
   иЩ mountCondition;
   иЩ targetCondition;
   String team;
   до catType;

   public static 9O getLootContext(ГЕ var0, ЪЮ var1) {
      return new 9O$ж(var0.getServerWorld())
         .withParameter(西т.THIS_ENTITY, var1)
         .withParameter(西т.field_237457_g_, var0.getPositionVec())
         .withRandom(var0.getRNG())
         .build(0у.field_237454_j_);
   }

   public static void _г/* $VF was: 1г*/() {
      ANY = new иЩ(ды.ANY, щ4.ANY, эя.ANY, О西.ANY, дО.ANY, ФЮ.ALWAYS_TRUE, Ь弟.ANY, Цг.ANY, Чы.field_234635_a_, (String)null, (до)null);
   }

   private иЩ(ды var1, щ4 var2, эя var3, О西 var4, дО var5, ФЮ var6, Ь弟 var7, Цг var8, Чы var9, иЩ var10, иЩ var11, String var12, до var13) {
      this.type = var1;
      this.distance = var2;
      this.location = var3;
      this.effects = var4;
      this.nbt = var5;
      this.flags = var6;
      this.equipment = var7;
      this.player = var8;
      this.fishingCondition = var9;
      this.mountCondition = var10;
      this.targetCondition = var11;
      this.team = var12;
      this.catType = var13;
   }

   public JsonElement serialize() {
      if (this == ANY) {
         return JsonNull.INSTANCE;
      } else {
         JsonObject var1 = new JsonObject();
         var1.add("type", this.type.serialize());
         var1.add("distance", this.distance.serialize());
         var1.add("location", this.location.serialize());
         var1.add("effects", this.effects.serialize());
         var1.add("nbt", this.nbt.serialize());
         var1.add("flags", this.flags.serialize());
         var1.add("equipment", this.equipment.serialize());
         var1.add("player", this.player.serialize());
         var1.add("fishing_hook", this.fishingCondition.func_234637_a_());
         var1.add("vehicle", this.mountCondition.serialize());
         var1.add("targeted_entity", this.targetCondition.serialize());
         var1.addProperty("team", this.team);
         if (this.catType != null) {
            var1.addProperty("catType", this.catType.toString());
         }

         return var1;
      }
   }

   private иЩ(ды var1, щ4 var2, эя var3, О西 var4, дО var5, ФЮ var6, Ь弟 var7, Цг var8, Чы var9, String var10, до var11) {
      this.type = var1;
      this.distance = var2;
      this.location = var3;
      this.effects = var4;
      this.nbt = var5;
      this.flags = var6;
      this.equipment = var7;
      this.player = var8;
      this.fishingCondition = var9;
      this.mountCondition = this;
      this.targetCondition = this;
      this.team = var10;
      this.catType = var11;
   }

   public boolean test(ГЕ var1, ЪЮ var2) {
      return this.test(var1.getServerWorld(), var1.getPositionVec(), var2);
   }

   public boolean test(Oм var1, Ды var2, ЪЮ var3) {
      if (this == ANY) {
         return true;
      } else if (var3 == null) {
         return false;
      } else if (!this.type.test(var3.getType())) {
         return false;
      } else {
         if (var2 == null) {
            if (this.distance != щ4.ANY) {
               return false;
            }
         } else if (!this.distance.test(var2.x, var2.y, var2.z, var3.getPosX(), var3.getPosY(), var3.getPosZ())) {
            return false;
         }

         if (!this.location.test(var1, var3.getPosX(), var3.getPosY(), var3.getPosZ())) {
            return false;
         } else if (!this.effects.test(var3)) {
            return false;
         } else if (!this.nbt.test(var3)) {
            return false;
         } else if (!this.flags.test(var3)) {
            return false;
         } else if (!this.equipment.test(var3)) {
            return false;
         } else if (!this.player.test(var3)) {
            return false;
         } else if (!this.fishingCondition.func_234638_a_(var3)) {
            return false;
         } else if (!this.mountCondition.test(var1, var2, var3.getRidingEntity())) {
            return false;
         } else if (!this.targetCondition.test(var1, var2, var3 instanceof 0Ф ? ((0Ф)var3).getAttackTarget() : null)) {
            return false;
         } else {
            if (this.team != null) {
               ъА var4 = var3.getTeam();
               if (var4 == null || !this.team.equals(var4.getName())) {
                  return false;
               }
            }

            return this.catType == null || var3 instanceof _Г && ((_Г)var3).getCatTypeName().equals(this.catType);
         }
      }
   }

   public static иЩ deserialize(JsonElement var0) {
      if (var0 != null && !var0.isJsonNull()) {
         JsonObject var1 = 必Ь.getJsonObject(var0, "entity");
         ды var2 = ды.deserialize(var1.get("type"));
         щ4 var3 = щ4.deserialize(var1.get("distance"));
         эя var4 = эя.deserialize(var1.get("location"));
         О西 var5 = О西.deserialize(var1.get("effects"));
         дО var6 = дО.deserialize(var1.get("nbt"));
         ФЮ var7 = ФЮ.deserialize(var1.get("flags"));
         Ь弟 var8 = Ь弟.deserialize(var1.get("equipment"));
         Цг var9 = Цг.deserialize(var1.get("player"));
         Чы var10 = Чы.func_234639_a_(var1.get("fishing_hook"));
         иЩ var11 = deserialize(var1.get("vehicle"));
         иЩ var12 = deserialize(var1.get("targeted_entity"));
         String var13 = 必Ь.getString(var1, "team", (String)null);
         до var14 = var1.has("catType") ? new до(必Ь.getString(var1, "catType")) : null;
         return new ОЩ()
            .type(var2)
            .distance(var3)
            .location(var4)
            .effects(var5)
            .nbt(var6)
            .flags(var7)
            .equipment(var8)
            .player(var9)
            .fishing(var10)
            .team(var13)
            .mount(var11)
            .target(var12)
            .catTypeOrNull(var14)
            .build();
      } else {
         return ANY;
      }
   }
}
