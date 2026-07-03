package sg;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.IntSet;
import it.unimi.dsi.fastutil.ints.IntSets;
import java.io.Closeable;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class зв implements AutoCloseable, Closeable, пЭ {
   Н3 texture;
   Logger LOGGER;
   Int2ObjectMap glyphInfos;
   float widthSpace;
   boolean blend = false;

   @Override
   public void close() {
      this.texture.close();
   }

   public static void як() {
      LOGGER = LogManager.getLogger();
   }

   @Override
   public IntSet func_230428_a_() {
      return IntSets.unmodifiable(this.glyphInfos.keySet());
   }

   public float getWidthSpace() {
      return this.widthSpace;
   }

   public boolean isBlend() {
      return this.blend;
   }

   @Override
   public 1ж getGlyphInfo(int var1) {
      return (1ж)this.glyphInfos.get(var1);
   }

   private зв(Н3 var1, Int2ObjectMap var2) {
      this.widthSpace = -1.0F;
      this.texture = var1;
      this.glyphInfos = var2;
   }
}
