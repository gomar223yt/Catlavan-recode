package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import java.util.Optional;

public class МТ extends Э衣 implements DynamicOps {
   п1 dynamicRegistries;
   DynamicOps ops;

   protected DataResult encode(Object var1, Object var2, мд var3, Codec var4) {
      Optional var5 = this.dynamicRegistries.func_230521_a_(var3);
      if (var5.isPresent()) {
         ДХ var6 = (ДХ)var5.get();
         Optional var7 = var6.getOptionalKey(var1);
         if (var7.isPresent()) {
            мд var8 = (мд)var7.get();
            return до.CODEC.encode(var8.getLocation(), this.ops, var2);
         }
      }

      return var4.encode(var1, this, var2);
   }

   private МТ(DynamicOps var1, п1 var2) {
      super(var1);
      this.dynamicRegistries = var2;
   }

   public static МТ create(DynamicOps var0, п1 var1) {
      return new МТ(var0, var1);
   }
}
