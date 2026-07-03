package sg;

import com.google.common.collect.Lists;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class МЦ extends эз implements lЫ {
   дН[] entities;
   еу bounds;

   public boolean test(Collection var1, int var2) {
      if (this.entities.length > 0) {
         ArrayList var3 = Lists.newArrayList(var1);

         for (дН var7 : this.entities) {
            boolean var8 = false;
            Iterator var9 = var3.iterator();

            while (var9.hasNext()) {
               9O var10 = (9O)var9.next();
               if (var7.testContext(var10)) {
                  var9.remove();
                  var8 = true;
                  break;
               }
            }

            if (!var8) {
               return false;
            }
         }
      }

      return this.bounds.test(var2);
   }

   public static МЦ fromBuilders(ОЩ... var0) {
      дН[] var1 = new дН[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         ОЩ var3 = var0[var2];
         var1[var2] = дН.createAndFromEntityCondition(var3.build());
      }

      return new МЦ(дН.ANY_AND, var1, еу.UNBOUNDED);
   }

   public static МЦ fromBounds(еу var0) {
      дН[] var1 = new дН[0];
      return new МЦ(дН.ANY_AND, var1, var0);
   }

   public МЦ(дН var1, дН[] var2, еу var3) {
      super(_в.ID, var1);
      this.entities = var2;
      this.bounds = var3;
   }

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.add("victims", дН.serializeConditionsIn(this.entities, var1));
      var2.add("unique_entity_types", this.bounds.serialize());
      return var2;
   }
}
