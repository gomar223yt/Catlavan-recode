package sg;

import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.RecordBuilder;
import java.util.Optional;
import java.util.function.Function;

final class ЭО$西 implements Function {
   кы memoryType;
   Optional memory;

   private void refreshMemory(ЭО var1) {
      var1.replaceMemory(this.memoryType, this.memory);
   }

   private ЭО$西(кы var1, Optional var2) {
      this.memoryType = var1;
      this.memory = var2;
   }

   private static ЭО$西 createCodec(кы var0, Optional var1) {
      return new ЭО$西(var0, var1);
   }

   public void encode(DynamicOps var1, RecordBuilder var2) {
      this.memoryType
         .getMemoryCodec()
         .ifPresent(var3 -> this.memory.ifPresent(var4 -> var2.add(2У.MEMORY_MODULE_TYPE.encodeStart(var1, this.memoryType), var3.encodeStart(var1, var4))));
   }
}
