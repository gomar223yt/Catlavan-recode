package sg;

import com.google.common.collect.Maps;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.RecordBuilder;
import com.mojang.serialization.RecordBuilder.AbstractStringBuilder;
import java.util.Map.Entry;

class 0т extends AbstractStringBuilder implements RecordBuilder {
   protected _т/* $VF was: 0т*/(аб var1) {
      super(var1);
   }

   protected ЛЛ append(String var1, 衣弟 var2, ЛЛ var3) {
      var3.put(var1, var2);
      return var3;
   }

   protected DataResult build(ЛЛ var1, 衣弟 var2) {
      if (var2 == null || var2 == жу.INSTANCE) {
         return DataResult.success(var1);
      } else if (!(var2 instanceof ЛЛ)) {
         return DataResult.error("mergeToMap called with not a map: " + var2, var2);
      } else {
         ЛЛ var3 = new ЛЛ(Maps.newHashMap(((ЛЛ)var2).getTagMap()));

         for (Entry var5 : var1.getTagMap().entrySet()) {
            var3.put((String)var5.getKey(), (衣弟)var5.getValue());
         }

         return DataResult.success(var3);
      }
   }

   protected ЛЛ initBuilder() {
      return new ЛЛ();
   }
}
