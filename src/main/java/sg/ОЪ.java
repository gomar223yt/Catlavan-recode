package sg;

import com.google.gson.JsonObject;

public class ОЪ extends эз implements lЫ {
   О西 effects;

   public boolean test(ГЕ var1) {
      return this.effects.test((ск)var1);
   }

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.add("effects", this.effects.serialize());
      return var2;
   }

   public ОЪ(дН var1, О西 var2) {
      super(р2.ID, var1);
      this.effects = var2;
   }

   public static ОЪ forEffect(О西 var0) {
      return new ОЪ(дН.ANY_AND, var0);
   }
}
