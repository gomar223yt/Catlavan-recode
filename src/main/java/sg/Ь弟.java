package sg;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;

public class Ь弟 {
   static Ь弟 ANY;
   Ют head;
   Ют chest;
   Ют legs;
   Ют feet;
   Ют mainHand;
   Ют offHand;
   Ь弟 WEARING_ILLAGER_BANNER;

   public JsonElement serialize() {
      if (this == ANY) {
         return JsonNull.INSTANCE;
      } else {
         JsonObject var1 = new JsonObject();
         var1.add("head", this.head.serialize());
         var1.add("chest", this.chest.serialize());
         var1.add("legs", this.legs.serialize());
         var1.add("feet", this.feet.serialize());
         var1.add("mainhand", this.mainHand.serialize());
         var1.add("offhand", this.offHand.serialize());
         return var1;
      }
   }

   public static Ь弟 deserialize(JsonElement var0) {
      if (var0 != null && !var0.isJsonNull()) {
         JsonObject var1 = 必Ь.getJsonObject(var0, "equipment");
         Ют var2 = Ют.deserialize(var1.get("head"));
         Ют var3 = Ют.deserialize(var1.get("chest"));
         Ют var4 = Ют.deserialize(var1.get("legs"));
         Ют var5 = Ют.deserialize(var1.get("feet"));
         Ют var6 = Ют.deserialize(var1.get("mainhand"));
         Ют var7 = Ют.deserialize(var1.get("offhand"));
         return new Ь弟(var2, var3, var4, var5, var6, var7);
      } else {
         return ANY;
      }
   }

   public Ь弟(Ют var1, Ют var2, Ют var3, Ют var4, Ют var5, Ют var6) {
      this.head = var1;
      this.chest = var2;
      this.legs = var3;
      this.feet = var4;
      this.mainHand = var5;
      this.offHand = var6;
   }

   public boolean test(ЪЮ var1) {
      if (this == ANY) {
         return true;
      } else if (!(var1 instanceof ск)) {
         return false;
      } else {
         ск var2 = (ск)var1;
         if (!this.head.test(var2.getItemStackFromSlot(м2.HEAD))) {
            return false;
         } else if (!this.chest.test(var2.getItemStackFromSlot(м2.CHEST))) {
            return false;
         } else if (!this.legs.test(var2.getItemStackFromSlot(м2.LEGS))) {
            return false;
         } else if (!this.feet.test(var2.getItemStackFromSlot(м2.FEET))) {
            return false;
         } else {
            return !this.mainHand.test(var2.getItemStackFromSlot(м2.MAINHAND)) ? false : this.offHand.test(var2.getItemStackFromSlot(м2.OFFHAND));
         }
      }
   }

   public static void _И/* $VF was: 4И*/() {
      ANY = new Ь弟(Ют.ANY, Ют.ANY, Ют.ANY, Ют.ANY, Ют.ANY, Ют.ANY);
      WEARING_ILLAGER_BANNER = new Ь弟(чН.create().item(оТ.WHITE_BANNER).nbt(2Е.createIllagerBanner().getTag()).build(), Ют.ANY, Ют.ANY, Ют.ANY, Ют.ANY, Ют.ANY);
   }
}
