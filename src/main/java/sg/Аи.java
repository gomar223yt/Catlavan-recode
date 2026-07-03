package sg;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class Аи implements lЫ {
   еу amplifier;
   еу duration;
   Boolean ambient;
   Boolean visible;

   public boolean test(хЛ var1) {
      if (var1 == null) {
         return false;
      } else if (!this.amplifier.test(var1.getAmplifier())) {
         return false;
      } else if (!this.duration.test(var1.getDuration())) {
         return false;
      } else {
         return this.ambient != null && this.ambient != var1.isAmbient() ? false : this.visible == null || this.visible == var1.doesShowParticles();
      }
   }

   public JsonElement serialize() {
      JsonObject var1 = new JsonObject();
      var1.add("amplifier", this.amplifier.serialize());
      var1.add("duration", this.duration.serialize());
      var1.addProperty("ambient", this.ambient);
      var1.addProperty("visible", this.visible);
      return var1;
   }

   public Аи() {
      this(еу.UNBOUNDED, еу.UNBOUNDED, (Boolean)null, (Boolean)null);
   }

   public static Аи deserialize(JsonObject var0) {
      еу var1 = еу.fromJson(var0.get("amplifier"));
      еу var2 = еу.fromJson(var0.get("duration"));
      Boolean var3 = var0.has("ambient") ? 必Ь.getBoolean(var0, "ambient") : null;
      Boolean var4 = var0.has("visible") ? 必Ь.getBoolean(var0, "visible") : null;
      return new Аи(var1, var2, var3, var4);
   }

   public Аи(еу var1, еу var2, Boolean var3, Boolean var4) {
      this.amplifier = var1;
      this.duration = var2;
      this.ambient = var3;
      this.visible = var4;
   }
}
