package sg;

import com.google.gson.JsonObject;

public class НЛ extends эз implements lЫ {
   еу signalStrength;
   дН projectile;

   public static НЛ create(еу var0, дН var1) {
      return new НЛ(дН.ANY_AND, var0, var1);
   }

   public НЛ(дН var1, еу var2, дН var3) {
      super(эц.ID, var1);
      this.signalStrength = var2;
      this.projectile = var3;
   }

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.add("signal_strength", this.signalStrength.serialize());
      var2.add("projectile", this.projectile.serializeConditions(var1));
      return var2;
   }

   public boolean test(9O var1, Ды var2, int var3) {
      return !this.signalStrength.test(var3) ? false : this.projectile.testContext(var1);
   }
}
