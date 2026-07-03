package sg;

import com.mojang.datafixers.DataFixer;
import java.io.File;
import java.util.function.Supplier;

public class ЕЖ implements AutoCloseable {
   Чэ field_227077_a_;
   DataFixer dataFixer;
   ЖЩ field_219167_a;

   public static int getDataVersion(ЛЛ var0) {
      return var0.contains("DataVersion", 99) ? var0.getInt("DataVersion") : -1;
   }

   public void func_227079_i_() {
      this.field_227077_a_.func_227088_a_().join();
   }

   public ЛЛ func_235968_a_(мд var1, Supplier var2, ЛЛ var3) {
      int var4 = getDataVersion(var3);
      short var5 = 1493;
      if (var4 < 1493) {
         var3 = ЦР.update(this.dataFixer, пС.CHUNK, var3, var4, 1493);
         if (var3.getCompound("Level").getBoolean("hasLegacyStructureData")) {
            if (this.field_219167_a == null) {
               this.field_219167_a = ЖЩ.func_236992_a_(var1, (Еш)var2.get());
            }

            var3 = this.field_219167_a.func_212181_a(var3);
         }
      }

      var3 = ЦР.update(this.dataFixer, пС.CHUNK, var3, Math.max(1493, var4));
      if (var4 < Тщ.getVersion().getWorldVersion()) {
         var3.putInt("DataVersion", Тщ.getVersion().getWorldVersion());
      }

      return var3;
   }

   public void writeChunk(ъС var1, ЛЛ var2) {
      this.field_227077_a_.func_227093_a_(var1, var2);
      if (this.field_219167_a != null) {
         this.field_219167_a.func_208216_a(var1.asLong());
      }
   }

   @Override
   public void close() {
      this.field_227077_a_.close();
   }

   public ЕЖ(File var1, DataFixer var2, boolean var3) {
      this.dataFixer = var2;
      this.field_227077_a_ = new Чэ(var1, var3, "chunk");
   }

   public ЛЛ readChunk(ъС var1) {
      return this.field_227077_a_.func_227090_a_(var1);
   }
}
