package sg;

import com.google.common.collect.Lists;
import java.io.DataInput;
import java.util.ArrayList;

class 7 implements ею {
   @Override
   public String getTagName() {
      return "TAG_List";
   }

   public Мк readNBT(DataInput var1, int var2, _5 var3) {
      var3.read(296L);
      if (var2 > 512) {
         throw new RuntimeException("Tried to read NBT tag with too high complexity, depth > 512");
      } else {
         byte var4 = var1.readByte();
         int var5 = var1.readInt();
         if (var4 == 0 && var5 > 0) {
            throw new RuntimeException("Missing type on ListTag");
         } else {
            var3.read(32L * (long)var5);
            ею var6 = гЧ.getGetTypeByID(var4);
            ArrayList var7 = Lists.newArrayListWithCapacity(var5);

            for (int var8 = 0; var8 < var5; var8++) {
               var7.add(var6.readNBT(var1, var2 + 1, var3));
            }

            return new Мк(var7, var4);
         }
      }
   }

   @Override
   public String getName() {
      return "LIST";
   }
}
