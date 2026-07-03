package sg;

import com.mojang.serialization.DataResult;
import com.mojang.serialization.Decoder;
import com.mojang.serialization.DynamicOps;
import java.util.Collection;
import java.util.function.BiFunction;

public interface Я弟 extends BiFunction {
   static Я弟 create(Йу var0) {
      return new СУ(var0);
   }

   DataResult decode(DynamicOps var1, мд var2, мд var3, Decoder var4);

   Collection getRegistryObjects(мд var1);
}
