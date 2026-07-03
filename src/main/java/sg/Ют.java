package sg;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import java.util.Map;
import java.util.function.BiFunction;

public class Ют implements BiFunction {
   еъ tag;
   ф9 item;
   еу count;
   еу durability;
   ЪК[] enchantments;
   ЪК[] bookEnchantments;
   хи potion;
   дО nbt;
   static Ют ANY;

   public Ют(еъ var1, ф9 var2, еу var3, еу var4, ЪК[] var5, ЪК[] var6, хи var7, дО var8) {
      this.tag = var1;
      this.item = var2;
      this.count = var3;
      this.durability = var4;
      this.enchantments = var5;
      this.bookEnchantments = var6;
      this.potion = var7;
      this.nbt = var8;
   }

   public Ют() {
      this.tag = null;
      this.item = null;
      this.potion = null;
      this.count = еу.UNBOUNDED;
      this.durability = еу.UNBOUNDED;
      this.enchantments = ЪК.enchantments;
      this.bookEnchantments = ЪК.enchantments;
      this.nbt = дО.ANY;
   }

   public boolean test(мЕ var1) {
      if (this == ANY) {
         return true;
      } else if (this.tag != null && !this.tag.contains(var1.getItem())) {
         return false;
      } else if (this.item != null && var1.getItem() != this.item) {
         return false;
      } else if (!this.count.test(var1.getCount())) {
         return false;
      } else if (!this.durability.isUnbounded() && !var1.isDamageable()) {
         return false;
      } else if (!this.durability.test(var1.getMaxDamage() - var1.getDamage())) {
         return false;
      } else if (!this.nbt.test(var1)) {
         return false;
      } else {
         if (this.enchantments.length > 0) {
            Map var2 = ЯО.deserializeEnchantments(var1.getEnchantmentTagList());

            for (ЪК var6 : this.enchantments) {
               if (!var6.test(var2)) {
                  return false;
               }
            }
         }

         if (this.bookEnchantments.length > 0) {
            Map var7 = ЯО.deserializeEnchantments(必ы.getEnchantments(var1));

            for (ЪК var12 : this.bookEnchantments) {
               if (!var12.test(var7)) {
                  return false;
               }
            }
         }

         хи var8 = Ьь.getPotionFromItem(var1);
         return this.potion == null || this.potion == var8;
      }
   }

   public static void ЯЫх() {
      ANY = new Ют();
   }

   public static Ют[] deserializeArray(JsonElement var0) {
      if (var0 != null && !var0.isJsonNull()) {
         JsonArray var1 = 必Ь.getJsonArray(var0, "items");
         Ют[] var2 = new Ют[var1.size()];

         for (int var3 = 0; var3 < var2.length; var3++) {
            var2[var3] = deserialize(var1.get(var3));
         }

         return var2;
      } else {
         return new Ют[0];
      }
   }

   public JsonElement serialize() {
      if (this == ANY) {
         return JsonNull.INSTANCE;
      } else {
         JsonObject var1 = new JsonObject();
         if (this.item != null) {
            var1.addProperty("item", 2У.ITEM.getKey(this.item).toString());
         }

         if (this.tag != null) {
            var1.addProperty("tag", зж.getManager().getItemTags().getValidatedIdFromTag(this.tag).toString());
         }

         var1.add("count", this.count.serialize());
         var1.add("durability", this.durability.serialize());
         var1.add("nbt", this.nbt.serialize());
         if (this.enchantments.length > 0) {
            JsonArray var2 = new JsonArray();

            for (ЪК var6 : this.enchantments) {
               var2.add(var6.serialize());
            }

            var1.add("enchantments", var2);
         }

         if (this.bookEnchantments.length > 0) {
            JsonArray var7 = new JsonArray();

            for (ЪК var11 : this.bookEnchantments) {
               var7.add(var11.serialize());
            }

            var1.add("stored_enchantments", var7);
         }

         if (this.potion != null) {
            var1.addProperty("potion", 2У.POTION.getKey(this.potion).toString());
         }

         return var1;
      }
   }

   public static Ют deserialize(JsonElement var0) {
      if (var0 != null && !var0.isJsonNull()) {
         JsonObject var1 = 必Ь.getJsonObject(var0, "item");
         еу var2 = еу.fromJson(var1.get("count"));
         еу var3 = еу.fromJson(var1.get("durability"));
         if (var1.has("data")) {
            throw new JsonParseException("Disallowed data tag found");
         } else {
            дО var4 = дО.deserialize(var1.get("nbt"));
            ф9 var5 = null;
            if (var1.has("item")) {
               до var6 = new до(必Ь.getString(var1, "item"));
               var5 = (ф9)2У.ITEM.getOptional(var6).orElseThrow(() -> new JsonSyntaxException("Unknown item id '" + var6 + "'"));
            }

            еъ var10 = null;
            if (var1.has("tag")) {
               до var7 = new до(必Ь.getString(var1, "tag"));
               var10 = зж.getManager().getItemTags().get(var7);
               if (var10 == null) {
                  throw new JsonSyntaxException("Unknown item tag '" + var7 + "'");
               }
            }

            хи var11 = null;
            if (var1.has("potion")) {
               до var8 = new до(必Ь.getString(var1, "potion"));
               var11 = (хи)2У.POTION.getOptional(var8).orElseThrow(() -> new JsonSyntaxException("Unknown potion '" + var8 + "'"));
            }

            ЪК[] var12 = ЪК.deserializeArray(var1.get("enchantments"));
            ЪК[] var9 = ЪК.deserializeArray(var1.get("stored_enchantments"));
            return new Ют(var10, var5, var2, var3, var12, var9, var11, var4);
         }
      } else {
         return ANY;
      }
   }
}
