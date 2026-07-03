package sg;

import com.google.gson.JsonObject;

public class Ш西 extends эз implements lЫ {
   щ4 distance;
   еу duration;

   public static Ш西 forDistance(щ4 var0) {
      return new Ш西(дН.ANY_AND, var0, еу.UNBOUNDED);
   }

   public boolean test(ГЕ var1, Ды var2, int var3) {
      return !this.distance.test(var2.x, var2.y, var2.z, var1.getPosX(), var1.getPosY(), var1.getPosZ()) ? false : this.duration.test(var3);
   }

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.add("distance", this.distance.serialize());
      var2.add("duration", this.duration.serialize());
      return var2;
   }

   public Ш西(дН var1, щ4 var2, еу var3) {
      super(诶Я.ID, var1);
      this.distance = var2;
      this.duration = var3;
   }
}
