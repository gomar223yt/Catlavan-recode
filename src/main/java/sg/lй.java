package sg;

import com.google.gson.JsonObject;
import java.util.Collection;
import java.util.stream.Stream;

public class lй extends эз implements lЫ {
   дН[] victims;

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      var2.add("victims", дН.serializeConditionsIn(this.victims, var1));
      return var2;
   }

   public static lй channeledLightning(иЩ... var0) {
      return new lй(дН.ANY_AND, Stream.of(var0).map(дН::createAndFromEntityCondition).toArray(дН[]::new));
   }

   public boolean test(Collection var1) {
      for (дН var5 : this.victims) {
         boolean var6 = false;

         for (9O var8 : var1) {
            if (var5.testContext(var8)) {
               var6 = true;
               break;
            }
         }

         if (!var6) {
            return false;
         }
      }

      return true;
   }

   public lй(дН var1, дН[] var2) {
      super(пO.ID, var1);
      this.victims = var2;
   }
}
