package sg;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;

public class щ4 {
   static щ4 ANY;
   ЯЫ x;
   ЯЫ y;
   ЯЫ z;
   ЯЫ horizontal;
   ЯЫ absolute;

   public JsonElement serialize() {
      if (this == ANY) {
         return JsonNull.INSTANCE;
      } else {
         JsonObject var1 = new JsonObject();
         var1.add("x", this.x.serialize());
         var1.add("y", this.y.serialize());
         var1.add("z", this.z.serialize());
         var1.add("horizontal", this.horizontal.serialize());
         var1.add("absolute", this.absolute.serialize());
         return var1;
      }
   }

   public static щ4 deserialize(JsonElement var0) {
      if (var0 != null && !var0.isJsonNull()) {
         JsonObject var1 = 必Ь.getJsonObject(var0, "distance");
         ЯЫ var2 = ЯЫ.fromJson(var1.get("x"));
         ЯЫ var3 = ЯЫ.fromJson(var1.get("y"));
         ЯЫ var4 = ЯЫ.fromJson(var1.get("z"));
         ЯЫ var5 = ЯЫ.fromJson(var1.get("horizontal"));
         ЯЫ var6 = ЯЫ.fromJson(var1.get("absolute"));
         return new щ4(var2, var3, var4, var5, var6);
      } else {
         return ANY;
      }
   }

   public static щ4 forVertical(ЯЫ var0) {
      return new щ4(ЯЫ.UNBOUNDED, var0, ЯЫ.UNBOUNDED, ЯЫ.UNBOUNDED, ЯЫ.UNBOUNDED);
   }

   public щ4(ЯЫ var1, ЯЫ var2, ЯЫ var3, ЯЫ var4, ЯЫ var5) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
      this.horizontal = var4;
      this.absolute = var5;
   }

   public static void _х() {
      ANY = new щ4(ЯЫ.UNBOUNDED, ЯЫ.UNBOUNDED, ЯЫ.UNBOUNDED, ЯЫ.UNBOUNDED, ЯЫ.UNBOUNDED);
   }

   public boolean test(double var1, double var3, double var5, double var7, double var9, double var11) {
      float var13 = (float)(var1 - var7);
      float var14 = (float)(var3 - var9);
      float var15 = (float)(var5 - var11);
      if (!this.x.test(УХ.abs(var13)) || !this.y.test(УХ.abs(var14)) || !this.z.test(УХ.abs(var15))) {
         return false;
      } else {
         return !this.horizontal.testSquared((double)(var13 * var13 + var15 * var15))
            ? false
            : this.absolute.testSquared((double)(var13 * var13 + var14 * var14 + var15 * var15));
      }
   }

   public static щ4 forHorizontal(ЯЫ var0) {
      return new щ4(ЯЫ.UNBOUNDED, ЯЫ.UNBOUNDED, ЯЫ.UNBOUNDED, var0, ЯЫ.UNBOUNDED);
   }
}
