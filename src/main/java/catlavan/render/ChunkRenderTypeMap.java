package catlavan.render;

import java.util.Arrays;
import java.util.Collection;
import java.util.function.Function;
import sg.Аж;

public class ChunkRenderTypeMap implements Function {
   Object[] values = new Object[Аж.CHUNK_RENDER_TYPES.length];

   public Object get(Аж var1) {
      return this.values[var1.ordinal()];
   }

   public Collection getAll() {
      return Arrays.asList(this.values);
   }

   public ChunkRenderTypeMap(Function var1) {
      Аж[] var2 = Аж.CHUNK_RENDER_TYPES;
      this.values = new Object[var2.length];

      for (int var3 = 0; var3 < var2.length; var3++) {
         Аж var4 = var2[var3];
         Object var5 = var1.apply(var4);
         this.values[var4.ordinal()] = var5;
      }

      for (int var6 = 0; var6 < this.values.length; var6++) {
         if (this.values[var6] == null) {
            throw new RuntimeException("Missing value at index: " + var6);
         }
      }
   }
}
