package sg;

import com.google.gson.JsonObject;
import java.util.Collection;

public class ТЭ extends эз implements lЫ {
   Ют rod;
   дН entity;
   Ют item;

   public ТЭ(дН var1, Ют var2, дН var3, Ют var4) {
      super(з衣.ID, var1);
      this.rod = var2;
      this.entity = var3;
      this.item = var4;
   }

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.add("rod", this.rod.serialize());
      var2.add("entity", this.entity.serializeConditions(var1));
      var2.add("item", this.item.serialize());
      return var2;
   }

   public static ТЭ create(Ют var0, иЩ var1, Ют var2) {
      return new ТЭ(дН.ANY_AND, var0, дН.createAndFromEntityCondition(var1), var2);
   }

   public boolean test(мЕ var1, 9O var2, Collection var3) {
      if (!this.rod.test(var1)) {
         return false;
      } else if (!this.entity.testContext(var2)) {
         return false;
      } else {
         if (this.item != Ют.ANY) {
            boolean var4 = false;
            ЪЮ var5 = (ЪЮ)var2.get(西т.THIS_ENTITY);
            if (var5 instanceof нр) {
               нр var6 = (нр)var5;
               if (this.item.test(var6.getItem())) {
                  var4 = true;
               }
            }

            for (мЕ var7 : var3) {
               if (this.item.test(var7)) {
                  var4 = true;
                  break;
               }
            }

            if (!var4) {
               return false;
            }
         }

         return true;
      }
   }
}
