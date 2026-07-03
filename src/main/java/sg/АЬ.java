package sg;

import com.google.gson.JsonObject;
import java.lang.constant.Constable;
import java.util.List;
import java.util.function.Supplier;

class АЬ implements Constable, Comparable {
   й2 field_216218_b;
   Ъу action;
   й2 field_216220_d;
   String source;
   String target;

   public void func_216216_a(Supplier var1, 衣弟 var2) {
      List var3 = this.field_216218_b.func_218071_a(var2);
      if (!var3.isEmpty()) {
         this.action.runAction((衣弟)var1.get(), this.field_216220_d, var3);
      }
   }

   private АЬ(String var1, String var2, Ъу var3) {
      this.source = var1;
      this.field_216218_b = 6г.parsePath(var1);
      this.target = var2;
      this.field_216220_d = 6г.parsePath(var2);
      this.action = var3;
   }

   public JsonObject serialize() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("source", this.source);
      var1.addProperty("target", this.target);
      var1.addProperty("op", this.action.op);
      return var1;
   }

   public static АЬ deserialize(JsonObject var0) {
      String var1 = 必Ь.getString(var0, "source");
      String var2 = 必Ь.getString(var0, "target");
      Ъу var3 = Ъу.getByName(必Ь.getString(var0, "op"));
      return new АЬ(var1, var2, var3);
   }
}
