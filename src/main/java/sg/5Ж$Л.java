package sg;

import com.google.common.collect.Lists;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Function;

public class 5Ж$Л implements Function {
   1Х type;
   UUID id;
   щЖ name;
   List tooltip;

   public static 5Ж$Л deserialize(щЖ var0) {
      ЛЛ var1 = 1г.getTagFromJson(var0.getString());
      рЗ var2 = щЖ$西.getComponentFromJson(var1.getString("name"));
      1Х var3 = (1Х)2У.ENTITY_TYPE.getOrDefault(new до(var1.getString("type")));
      UUID var4 = UUID.fromString(var1.getString("id"));
      return new 5Ж$Л(var3, var4, var2);
   }

   public _Ж$Л/* $VF was: 5Ж$Л*/(1Х var1, UUID var2, щЖ var3) {
      this.type = var1;
      this.id = var2;
      this.name = var3;
   }

   public List getTooltip() {
      if (this.tooltip == null) {
         this.tooltip = Lists.newArrayList();
         if (this.name != null) {
            this.tooltip.add(this.name);
         }

         this.tooltip.add(new йа("gui.entity_tooltip.type", this.type.getName()));
         this.tooltip.add(new аЖ(this.id.toString()));
      }

      return this.tooltip;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         5Ж$Л var2 = (5Ж$Л)var1;
         return this.type.equals(var2.type) && this.id.equals(var2.id) && Objects.equals(this.name, var2.name);
      } else {
         return false;
      }
   }

   public static 5Ж$Л deserialize(JsonElement var0) {
      if (!var0.isJsonObject()) {
         return null;
      } else {
         JsonObject var1 = var0.getAsJsonObject();
         1Х var2 = (1Х)2У.ENTITY_TYPE.getOrDefault(new до(必Ь.getString(var1, "type")));
         UUID var3 = UUID.fromString(必Ь.getString(var1, "id"));
         рЗ var4 = щЖ$西.getComponentFromJson(var1.get("name"));
         return new 5Ж$Л(var2, var3, var4);
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.type.hashCode();
      var1 = 31 * var1 + this.id.hashCode();
      return 31 * var1 + (this.name != null ? this.name.hashCode() : 0);
   }

   public JsonElement serialize() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("type", 2У.ENTITY_TYPE.getKey(this.type).toString());
      var1.addProperty("id", this.id.toString());
      if (this.name != null) {
         var1.add("name", щЖ$西.toJsonTree(this.name));
      }

      return var1;
   }
}
