package sg;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonPrimitive;
import java.util.function.Function;

public class дО implements Function {
   static дО ANY;
   ЛЛ tag;

   public static дО deserialize(JsonElement var0) {
      if (var0 != null && !var0.isJsonNull()) {
         ЛЛ var1 = 1г.getTagFromJson(必Ь.getString(var0, "nbt"));
         return new дО(var1);
      } else {
         return ANY;
      }
   }

   public boolean test(мЕ var1) {
      return this == ANY ? true : this.test(var1.getTag());
   }

   public static ЛЛ writeToNBTWithSelectedItem(ЪЮ var0) {
      ЛЛ var1 = var0.writeWithoutTypeId(new ЛЛ());
      if (var0 instanceof М3) {
         мЕ var2 = ((М3)var0).inventory.getCurrentItem();
         if (!var2.isEmpty()) {
            var1.put("SelectedItem", var2.write(new ЛЛ()));
         }
      }

      return var1;
   }

   public JsonElement serialize() {
      return (JsonElement)(this != ANY && this.tag != null ? new JsonPrimitive(this.tag.toString()) : JsonNull.INSTANCE);
   }

   public boolean test(ЪЮ var1) {
      return this == ANY ? true : this.test(writeToNBTWithSelectedItem(var1));
   }

   public boolean test(衣弟 var1) {
      return var1 == null ? this == ANY : this.tag == null || ЦР.areNBTEquals(this.tag, var1, true);
   }

   public дО(ЛЛ var1) {
      this.tag = var1;
   }

   public static void В0() {
      ANY = new дО((ЛЛ)null);
   }
}
