package sg;

import com.google.gson.JsonObject;

public class Щю extends эз implements lЫ {
   эя location;

   public static Щю villageHero() {
      return new Щю(Сl.HERO_OF_THE_VILLAGE.id, дН.ANY_AND, эя.ANY);
   }

   public Щю(до var1, дН var2, эя var3) {
      super(var1, var2);
      this.location = var3;
   }

   public boolean test(Oм var1, double var2, double var4, double var6) {
      return this.location.test(var1, var2, var4, var6);
   }

   public static Щю forLocation(эя var0) {
      return new Щю(Сl.LOCATION.id, дН.ANY_AND, var0);
   }

   public static Щю sleptInBed() {
      return new Щю(Сl.SLEPT_IN_BED.id, дН.ANY_AND, эя.ANY);
   }

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.add("location", this.location.serialize());
      return var2;
   }
}
