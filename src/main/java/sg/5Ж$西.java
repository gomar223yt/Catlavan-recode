package sg;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Objects;
import java.util.function.Function;

public class 5Ж$西 implements Function {
   public _Ж$西/* $VF was: 5Ж$西*/(мЕ var1) {
      this(var1.getItem(), var1.getCount(), var1.getTag() != null ? var1.getTag().copy() : null);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         5Ж$西 var2 = (5Ж$西)var1;
         return this.count == var2.count && this.item.equals(var2.item) && Objects.equals(this.tag, var2.tag);
      } else {
         return false;
      }
   }

   private static 5Ж$西 deserialize(щЖ var0) {
      ЛЛ var1 = 1г.getTagFromJson(var0.getString());
      return new 5Ж$西(мЕ.read(var1));
   }

   @Override
   public int hashCode() {
      int var1 = this.item.hashCode();
      var1 = 31 * var1 + this.count;
      return 31 * var1 + (this.tag != null ? this.tag.hashCode() : 0);
   }

   public мЕ createStack() {
      if (this.stack == null) {
         this.stack = new мЕ(this.item, this.count);
         if (this.tag != null) {
            this.stack.setTag(this.tag);
         }
      }

      return this.stack;
   }

   private JsonElement serialize() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("id", 2У.ITEM.getKey(this.item).toString());
      if (this.count != 1) {
         var1.addProperty("count", this.count);
      }

      if (this.tag != null) {
         var1.addProperty("tag", this.tag.toString());
      }

      return var1;
   }

   private static 5Ж$西 deserialize(JsonElement var0) {
      if (var0.isJsonPrimitive()) {
         return new 5Ж$西((ф9)2У.ITEM.getOrDefault(new до(var0.getAsString())), 1, (ЛЛ)null);
      } else {
         JsonObject var1 = 必Ь.getJsonObject(var0, "item");
         ф9 var2 = (ф9)2У.ITEM.getOrDefault(new до(必Ь.getString(var1, "id")));
         int var3 = 必Ь.getInt(var1, "count", 1);
         if (var1.has("tag")) {
            String var4 = 必Ь.getString(var1, "tag");
            ЛЛ var5 = 1г.getTagFromJson(var4);
            return new 5Ж$西(var2, var3, var5);
         } else {
            return new 5Ж$西(var2, var3, (ЛЛ)null);
         }
      }
   }

   _Ж$西/* $VF was: 5Ж$西*/(ф9 var1, int var2, ЛЛ var3) {
      this.item = var1;
      this.count = var2;
      this.tag = var3;
   }
}
