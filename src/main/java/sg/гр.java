package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.schemas.Schema;
import java.util.function.Consumer;

class гр extends И implements Consumer {
   @Override
   protected Typed fix(Typed var1) {
      return var1.update(DSL.remainderFinder(), 16::fixTagCustomName);
   }

   гр(Schema var1, boolean var2, String var3, TypeReference var4, String var5) {
      super(var1, var2, var3, var4, var5);
   }
}
