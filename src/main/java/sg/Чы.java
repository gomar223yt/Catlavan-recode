package sg;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.function.Predicate;

public class Чы implements Predicate, щй, _Ъ {
   boolean field_234636_b_;
   static Чы field_234635_a_;

   private Чы(boolean var1) {
      this.field_234636_b_ = var1;
   }

   public JsonElement func_234637_a_() {
      if (this == field_234635_a_) {
         return JsonNull.INSTANCE;
      } else {
         JsonObject var1 = new JsonObject();
         var1.add("in_open_water", new JsonPrimitive(this.field_234636_b_));
         return var1;
      }
   }

   public static Чы func_234639_a_(JsonElement var0) {
      if (var0 != null && !var0.isJsonNull()) {
         JsonObject var1 = 必Ь.getJsonObject(var0, "fishing_hook");
         JsonElement var2 = var1.get("in_open_water");
         return var2 != null ? new Чы(必Ь.getBoolean(var2, "in_open_water")) : field_234635_a_;
      } else {
         return field_234635_a_;
      }
   }

   public static void жк() {
      field_234635_a_ = new Чы(false);
   }

   public static Чы func_234640_a_(boolean var0) {
      return new Чы(var0);
   }

   public boolean func_234638_a_(ЪЮ var1) {
      if (this == field_234635_a_) {
         return true;
      } else if (!(var1 instanceof ЭI)) {
         return false;
      } else {
         ЭI var2 = (ЭI)var1;
         return this.field_234636_b_ == var2.func_234605_g_();
      }
   }
}
