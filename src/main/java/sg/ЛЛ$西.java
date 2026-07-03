package sg;

import com.google.common.collect.Maps;
import java.io.DataInput;
import java.util.HashMap;

class ЛЛ$西 implements ею {
   @Override
   public String getName() {
      return "COMPOUND";
   }

   public ЛЛ readNBT(DataInput var1, int var2, _5 var3) {
      var3.read(384L);
      if (var2 > 512) {
         throw new RuntimeException("Tried to read NBT tag with too high complexity, depth > 512");
      } else {
         HashMap var4 = Maps.newHashMap();

         byte var5;
         while ((var5 = ЛЛ.readType(var1, var3)) != 0) {
            String var6 = ЛЛ.readKey(var1, var3);
            var3.read((long)(224 + 16 * var6.length()));
            衣弟 var7 = ЛЛ.loadNBT(гЧ.getGetTypeByID(var5), var6, var1, var2 + 1, var3);
            if (var4.put(var6, var7) != null) {
               var3.read(288L);
            }
         }

         return new ЛЛ(var4);
      }
   }

   @Override
   public String getTagName() {
      return "TAG_Compound";
   }
}
