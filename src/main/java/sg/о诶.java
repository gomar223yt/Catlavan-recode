package sg;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;

public class о诶 {
   static о诶 ANY;
   еъ tag;
   Лм block;
   衣л statePredicate;
   дО nbtPredicate;

   public static void 诶Ы() {
      ANY = new о诶((еъ)null, (Лм)null, 衣л.EMPTY, дО.ANY);
   }

   public static о诶 deserialize(JsonElement var0) {
      if (var0 != null && !var0.isJsonNull()) {
         JsonObject var1 = 必Ь.getJsonObject(var0, "block");
         дО var2 = дО.deserialize(var1.get("nbt"));
         Лм var3 = null;
         if (var1.has("block")) {
            до var4 = new до(必Ь.getString(var1, "block"));
            var3 = (Лм)2У.BLOCK.getOrDefault(var4);
         }

         еъ var6 = null;
         if (var1.has("tag")) {
            до var5 = new до(必Ь.getString(var1, "tag"));
            var6 = зж.getManager().getBlockTags().get(var5);
            if (var6 == null) {
               throw new JsonSyntaxException("Unknown block tag '" + var5 + "'");
            }
         }

         衣л var7 = 衣л.deserializeProperties(var1.get("state"));
         return new о诶(var6, var3, var7, var2);
      } else {
         return ANY;
      }
   }

   public boolean test(Oм var1, цМ var2) {
      if (this == ANY) {
         return true;
      } else if (!var1.isBlockPresent(var2)) {
         return false;
      } else {
         йщ var3 = var1.getBlockState(var2);
         Лм var4 = var3.getBlock();
         if (this.tag != null && !this.tag.contains(var4)) {
            return false;
         } else if (this.block != null && var4 != this.block) {
            return false;
         } else if (!this.statePredicate.matches(var3)) {
            return false;
         } else {
            if (this.nbtPredicate != дО.ANY) {
               ев var5 = var1.getTileEntity(var2);
               if (var5 == null || !this.nbtPredicate.test(var5.write(new ЛЛ()))) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   public о诶(еъ var1, Лм var2, 衣л var3, дО var4) {
      this.tag = var1;
      this.block = var2;
      this.statePredicate = var3;
      this.nbtPredicate = var4;
   }

   public JsonElement serialize() {
      if (this == ANY) {
         return JsonNull.INSTANCE;
      } else {
         JsonObject var1 = new JsonObject();
         if (this.block != null) {
            var1.addProperty("block", 2У.BLOCK.getKey(this.block).toString());
         }

         if (this.tag != null) {
            var1.addProperty("tag", зж.getManager().getBlockTags().getValidatedIdFromTag(this.tag).toString());
         }

         var1.add("nbt", this.nbtPredicate.serialize());
         var1.add("state", this.statePredicate.toJsonElement());
         return var1;
      }
   }
}
