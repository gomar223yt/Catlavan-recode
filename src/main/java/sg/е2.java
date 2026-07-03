package sg;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;

public class е2 {
   еъ fluidTag;
   Хц fluid;
   衣л stateCondition;
   static е2 ANY;

   public е2(еъ var1, Хц var2, 衣л var3) {
      this.fluidTag = var1;
      this.fluid = var2;
      this.stateCondition = var3;
   }

   public static void ьы() {
      ANY = new е2((еъ)null, (Хц)null, 衣л.EMPTY);
   }

   public JsonElement serialize() {
      if (this == ANY) {
         return JsonNull.INSTANCE;
      } else {
         JsonObject var1 = new JsonObject();
         if (this.fluid != null) {
            var1.addProperty("fluid", 2У.FLUID.getKey(this.fluid).toString());
         }

         if (this.fluidTag != null) {
            var1.addProperty("tag", зж.getManager().getFluidTags().getValidatedIdFromTag(this.fluidTag).toString());
         }

         var1.add("state", this.stateCondition.toJsonElement());
         return var1;
      }
   }

   public boolean test(Oм var1, цМ var2) {
      if (this == ANY) {
         return true;
      } else if (!var1.isBlockPresent(var2)) {
         return false;
      } else {
         Сй var3 = var1.getFluidState(var2);
         Хц var4 = var3.getFluid();
         if (this.fluidTag != null && !this.fluidTag.contains(var4)) {
            return false;
         } else {
            return this.fluid != null && var4 != this.fluid ? false : this.stateCondition.matches(var3);
         }
      }
   }

   public static е2 deserialize(JsonElement var0) {
      if (var0 != null && !var0.isJsonNull()) {
         JsonObject var1 = 必Ь.getJsonObject(var0, "fluid");
         Хц var2 = null;
         if (var1.has("fluid")) {
            до var3 = new до(必Ь.getString(var1, "fluid"));
            var2 = (Хц)2У.FLUID.getOrDefault(var3);
         }

         еъ var5 = null;
         if (var1.has("tag")) {
            до var4 = new до(必Ь.getString(var1, "tag"));
            var5 = зж.getManager().getFluidTags().get(var4);
            if (var5 == null) {
               throw new JsonSyntaxException("Unknown fluid tag '" + var4 + "'");
            }
         }

         衣л var6 = 衣л.deserializeProperties(var1.get("state"));
         return new е2(var5, var2, var6);
      } else {
         return ANY;
      }
   }
}
