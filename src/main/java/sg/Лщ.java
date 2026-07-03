package sg;

import com.google.gson.JsonObject;

public class Лщ extends эз implements lЫ {
   дН entity;
   СЕ killingBlow;

   public static Лщ playerKilledEntity(ОЩ var0) {
      return new Лщ(Сl.PLAYER_KILLED_ENTITY.id, дН.ANY_AND, дН.createAndFromEntityCondition(var0.build()), СЕ.ANY);
   }

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.add("entity", this.entity.serializeConditions(var1));
      var2.add("killing_blow", this.killingBlow.serialize());
      return var2;
   }

   public boolean test(ГЕ var1, 9O var2, ЪЭ var3) {
      return !this.killingBlow.test(var1, var3) ? false : this.entity.testContext(var2);
   }

   public Лщ(до var1, дН var2, дН var3, СЕ var4) {
      super(var1, var2);
      this.entity = var3;
      this.killingBlow = var4;
   }

   public static Лщ entityKilledPlayer() {
      return new Лщ(Сl.ENTITY_KILLED_PLAYER.id, дН.ANY_AND, дН.ANY_AND, СЕ.ANY);
   }

   public static Лщ playerKilledEntity(ОЩ var0, ОЬ var1) {
      return new Лщ(Сl.PLAYER_KILLED_ENTITY.id, дН.ANY_AND, дН.createAndFromEntityCondition(var0.build()), var1.build());
   }

   public static Лщ playerKilledEntity() {
      return new Лщ(Сl.PLAYER_KILLED_ENTITY.id, дН.ANY_AND, дН.ANY_AND, СЕ.ANY);
   }
}
